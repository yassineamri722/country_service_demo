FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/country_service_demo-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
