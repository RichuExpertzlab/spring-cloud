# Stage 1: Build the JAR file
FROM maven:3.9-openjdk-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
# Download dependencies and build (skip tests for speed)
RUN mvn clean package -DskipTests

# Stage 2: Run the JAR file (smaller image)
FROM openjdk:17-jdk-slim
WORKDIR /app
# Copy JAR from build stage
COPY --from=build /app/target/*.jar app.jar
# Health check
HEALTHCHECK --interval=15s --timeout=5s --retries=5 \
    CMD curl -f http://localhost:${SERVER_PORT:-8080}/actuator/health || exit 1
ENTRYPOINT ["java", "-jar", "app.jar"]
