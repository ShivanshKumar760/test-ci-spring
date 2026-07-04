# Stage 1: Build the application
FROM maven:3.9-eclipse-temurin-26 AS build
WORKDIR /app

# Copy dependency files first to utilize Docker layer caching
COPY pom.xml .
RUN mvn dependency:go-offline -B 

# Copy source code and build the package
COPY src ./src
RUN mvn clean package -DskipTests -B 

# Stage 2: Run the application
FROM eclipse-temurin:26-jre-alpine
WORKDIR /app

# FIXED: Corrected group name from 'addgroup' to 'appgroup'
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
USER appuser

# Copies the built jar file from Stage 1
COPY --from=build /app/target/test_ci-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

# FIXED: Changed -q0- to -qO- (Capital letter O)
HEALTHCHECK --interval=30s --timeout=30s --start-period=30s --retries=3 \
    CMD wget -qO- http://localhost:8080/users/health || exit 1

ENTRYPOINT [ "java","-jar","app.jar" ]
