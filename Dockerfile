FROM eclipse-temurin:17-jdk-ubi9-minimal
ADD target/employeeApp.jar employeeApp.jar
ENTRYPOINT ["java", "-jar", "employeeApp.jar"]