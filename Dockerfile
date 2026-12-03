FROM eclipse-temurin:21-jre
LABEL org.opencontainers.image.source=https://github.com/DBramC/Jenkins-Basics-DevOps
WORKDIR /app
COPY target/demo-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
CMD ["java", "-jar", "app.jar"]
