# reto-aws-service

Person API built with **hexagonal architecture** (Spring Boot 2.7.3, Java 17, Gradle) for the PowerUp bootcamp (Reto 2).

## Domain

A `Person` has: `uuid` (auto-generated primary identifier), `identificationNumber` (unique business key), `name`, `email`.

## Endpoints

| Method | Path | Description | Success | Error |
|--------|------|-------------|---------|-------|
| POST | `/persons/` | Save a person (`uuid` generated server-side) | 201 | 409 if `identificationNumber` already exists |
| GET | `/persons/{identificationNumber}` | Get a person by identification number | 200 | 404 if not found |

Swagger UI: `/swagger-ui.html`. App port: **8090**.

## Architecture

```
PersonRestController (infrastructure/input/rest)
  -> IPersonHandler (application/handler)
    -> IPersonServicePort (domain/api) <- PersonUseCase (domain/usecase, pure Java)
      -> IPersonPersistencePort (domain/spi) <- PersonJpaAdapter (infrastructure/out/jpa/adapter)
        -> IPersonRepository + PersonEntity + PersonEntityMapper
```

The domain has no framework annotations; beans are wired manually in `infrastructure/configuration/BeanConfiguration`.

## Build & test

Requires **JDK 17**:

```bash
JAVA_HOME=/path/to/jdk17 ./gradlew clean test
```

## Run

### Local profile (default) — H2 in-memory

```bash
JAVA_HOME=/path/to/jdk17 ./gradlew bootRun
```

H2 console at `/h2-console`.

### RDS profile — PostgreSQL (AWS RDS)

Set the profile to `rds` and provide the datasource via environment variables (no secrets are committed):

```bash
export SPRING_PROFILES_ACTIVE=rds
export DB_URL="jdbc:postgresql://<rds-endpoint>:5432/retoawsdb?currentSchema=person_service&sslmode=require"
export DB_USERNAME=person_service
export DB_PASSWORD=<password>
java -jar build/libs/reto-aws-service-0.0.1-SNAPSHOT.jar
```

The microservice connects with a dedicated DB user and schema (`person_service`). Hibernate (`ddl-auto=update`) creates the `person` table in that schema on startup.
