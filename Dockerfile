# ============================================================================
# Multi-stage Dockerfile for MovieShark (Spring Boot Application)
# Optimized for production deployment on Render.com
# ============================================================================

# Stage 1: Build stage
# Using official Maven image with Java 17
FROM maven:3.9.6-eclipse-temurin-17 AS builder

WORKDIR /build

# Copy pom.xml and download dependencies (layer caching)
COPY pom.xml .
RUN mvn dependency:resolve

# Copy source code
COPY src ./src

# Build the application
RUN mvn clean package -DskipTests

# ============================================================================
# Stage 2: Runtime stage
# Using lightweight JDK runtime image
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Install curl for health checks (minimal size)
RUN apk add --no-cache curl

# Copy built JAR from builder stage
COPY --from=builder /build/target/movieshark-0.0.1-SNAPSHOT.jar app.jar

# Expose port
EXPOSE 8080

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=5s --retries=3 \
  CMD curl -f http://localhost:8080/actuator/health || exit 1

# Start the application
ENTRYPOINT ["java", "-jar", "app.jar"]
