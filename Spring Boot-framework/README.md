# Assignment 2 — Spring Framework (without Spring Boot)

This is a plain Maven Java application using Spring Framework 5.3 and Java 11.

## Architecture
`Main → StudentService → StudentRepository interface → InMemoryStudentRepository (ArrayList)`

Spring creates the repository and service beans from `AppConfig`. Constructor injection supplies the repository to the service.

## Run
Use JDK 11 and Maven:
```bash
mvn clean package
mvn exec:java
```

## Concepts
- IoC: control of object creation is handed to Spring.
- Bean: an object managed by the Spring container.
- ApplicationContext: Spring container that creates and provides beans.
- `@Configuration`: declares Java configuration.
- `@Bean`: registers the returned object as a Spring bean.
- Constructor injection: supplies required dependencies through a constructor.
- Service: business rules and validation.
- Repository: data storage and retrieval.

## Practice
Change the sample student details, add a missing-ID test, try an invalid age, and explain why `StudentService` depends on the interface rather than directly on `ArrayList`.
