Simple Spring example with two projects

This repository contains two simple Maven Spring Boot projects:

1) backend
   - A minimal REST API that exposes GET /hello and returns JSON {"message":"Hello from backend"}.
   - Runs on port 8080 by default.

2) caller-service
   - A simple Spring Boot application that calls the backend's /hello endpoint on startup and prints the response.
   - Configurable backend URL with the property `backend.url` (default: http://localhost:8080).

Prerequisites
- Java 17 (or compatible)
- Maven

Run
1. Start the backend:
   mvn -f backend spring-boot:run

2. In another terminal, start the caller-service:
   mvn -f caller-service spring-boot:run

You should see the caller-service print the JSON response from the backend.

Notes
- To change backend URL, run caller-service with -Dbackend.url=http://host:port
  e.g. mvn -Dbackend.url=http://localhost:8080 -f caller-service spring-boot:run
