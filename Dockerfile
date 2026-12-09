FROM eclipse-temurin:25-jre-alpine
RUN apk update && apk upgrade --no-cache
WORKDIR /app
COPY target/taskmanager-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
