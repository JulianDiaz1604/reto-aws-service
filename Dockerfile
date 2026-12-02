# ---- Build stage ----
FROM amazoncorretto:17 AS build
WORKDIR /app
RUN yum install -y findutils && yum clean all
COPY gradlew settings.gradle build.gradle ./
COPY gradle ./gradle
COPY src ./src
RUN chmod +x gradlew && ./gradlew bootJar -x test --no-daemon

# ---- Runtime stage ----
FROM amazoncorretto:17-alpine
WORKDIR /app
COPY --from=build /app/build/libs/reto-aws-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8090
ENTRYPOINT ["java", "-jar", "app.jar"]
