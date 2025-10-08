FROM openjdk:17-jdk-alpine
LABEL maintainer="cs.yuan.shi@gmail.com"

WORKDIR /app

COPY ./appapi-service-0.0.1-SNAPSHOT.jar iot-api-service.jar

EXPOSE 8090

ENTRYPOINT ["java", "-jar", "/app/iot-api-service.jar"]