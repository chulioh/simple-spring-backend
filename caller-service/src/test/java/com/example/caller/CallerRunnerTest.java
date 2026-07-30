package com.example.caller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doThrow;

@ExtendWith(MockitoExtension.class)
class CallerRunnerTest {

    @Mock
    private RestTemplate restTemplate;

    // Constructed manually so the @Value-injected backendUrl can be supplied
    private CallerRunner callerRunner;

    @BeforeEach
    void setUp() {
        callerRunner = new CallerRunner(restTemplate, "http://localhost:8080");
    }

    @Test
    void run_shouldCallBackendHelloEndpoint() throws Exception {
        // Arrange
        when(restTemplate.getForObject("http://localhost:8080/hello", String.class))
                .thenReturn("{\"message\":\"Hello from backend\"}");

        // Act
        callerRunner.run();

        // Assert
        verify(restTemplate).getForObject("http://localhost:8080/hello", String.class);
    }

    @Test
    void run_shouldHandleExceptionWithoutThrowing() throws Exception {
        // Arrange – simulate a network failure
        when(restTemplate.getForObject("http://localhost:8080/hello", String.class))
                .thenThrow(new RuntimeException("Connection refused"));

        // Act & Assert – exception must be swallowed; no exception propagated
        callerRunner.run();
    }

    @Test
    void run_shouldUseConfiguredBackendUrl() throws Exception {
        // Arrange – use a non-default backend URL
        CallerRunner customRunner = new CallerRunner(restTemplate, "http://backend-host:9090");
        when(restTemplate.getForObject("http://backend-host:9090/hello", String.class))
                .thenReturn("OK");

        // Act
        customRunner.run();

        // Assert
        verify(restTemplate).getForObject("http://backend-host:9090/hello", String.class);
    }
}
