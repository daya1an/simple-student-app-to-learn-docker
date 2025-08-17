FROM openjdk:17-jdk-slim

COPY build/libs/student-app-1.jar student-app-1.jar

ENTRYPOINT ["java", "-jar", "student-app-1.jar"]