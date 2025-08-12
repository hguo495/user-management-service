FROM openjdk:11-jre-slim

WORKDIR /app

# 使用ARG使其更灵活 (学校例子的优点)
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
