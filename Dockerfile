FROM eclipse-temurin:21-jdk-alpine

EXPOSE 8080

ADD target/springBoot-0.0.1-SNAPSHOT.jar app.jar

CMD ["java", "-jar", "app.jar"]