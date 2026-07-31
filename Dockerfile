# Stage 1: Build the application
FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /app

# Copy build configuration files
COPY pom.xml .
# If using Gradle, uncomment the next line and comment out pom.xml
# COPY build.gradle settings.gradle ./

# Copy source code
COPY src ./src

COPY mvnw .
COPY .mvn .mvn
RUN chmod +x mvnw
# Build the application inside the container
RUN ./mvnw clean package -DskipTests
# If using Gradle, use this instead: RUN ./gradlew clean bootJar

# Stage 2: Create the lightweight runtime image
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Copy the compiled JAR from the build stage
COPY --from=build /app/target/*.jar app.jar
# If using Gradle, use this instead: COPY --from=build /app/build/libs/*.jar app.jar

# Expose Spring Boot's default port
EXPOSE 8080

# Run the application with optimized memory settings
ENTRYPOINT ["java", "-jar", "app.jar"]
