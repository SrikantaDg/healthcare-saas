FROM openjdk:22-jdk-slim

# Install Maven
RUN apt-get update && apt-get install -y maven

# Set working directory
WORKDIR /app

# Copy source code
COPY . .

# Expose port
EXPOSE 8080

# Run Spring Boot app with Maven
CMD ["mvn", "spring-boot:run"]
