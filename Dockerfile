# Use a base image with Java
FROM eclipse-temurin:17-jdk

# Set working directory inside container
WORKDIR /app

# Expose the port your app runs on
EXPOSE 8080

# Copy the jar file into working directory
COPY target/OrderManagementSystem-0.0.1-SNAPSHOT.jar app.jar

# Run the jar file
ENTRYPOINT ["java", "-jar", "app.jar"]