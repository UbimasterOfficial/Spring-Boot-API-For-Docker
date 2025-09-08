# Use lightweight JDK Alpine image
FROM eclipse-temurin:17-jdk-alpine

# Set working directory
WORKDIR /app

# Copy JAR file from Maven build
COPY target/*.jar app.jar

# Expose Spring Boot port
EXPOSE 8081

# Run Spring Boot JAR
ENTRYPOINT ["java", "-jar", "app.jar"]
