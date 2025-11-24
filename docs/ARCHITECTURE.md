# Ecommerce Backend - Architecture (Monolithic)

## Overview
This repository contains a monolithic Spring Boot service implementing the backend for the ecommerce assessment.
Key goals: clarity for juniors, production patterns, solid testing and CI.

## Stack
- Java 25, Spring Boot 4.x
- MySQL (InnoDB)
- Redis (sessions & caching) - optional to enable
- HikariCP for pooling
- Spring Data JPA
- Mockito, JUnit5 for unit tests
- Testcontainers for integration tests
- GitHub Actions for CI/CD

## High Level Design
- Controllers: thin, only mapping & validation
- Services: business logic; transactional boundaries
- Repositories: persistence (Spring Data JPA)
- Config: centralized data source and security
- Exception handling: centralized controller advice
- Response format: ApiResponse<T>

## Local setup (dev)
1. Start MySQL and Redis (docker-compose included in /docker)
2. Run `mvn spring-boot:run -Dspring-boot.run.profiles=dev`
3. Use Postman to hit `/api/v1/products`

## Best Practices for contributors
- Use constructor injection
- Keep controllers thin
- Add new module tests: unit tests for logic; integration tests for DB flows
- Use Flyway for DB migrations (scripts in /flyway)
- Use MDC correlation-id for logs

## TODOs for next iteration
- Implement Spring Session with Redis
- Add OpenAPI (Swagger) doc generation
- Add rate limiting and API gateway if scaling horizontally
