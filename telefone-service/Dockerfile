FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY cliente-service/pom.xml cliente-service/pom.xml
COPY telefone-service/pom.xml telefone-service/pom.xml
COPY telefone-service/src telefone-service/src
RUN mvn -q -pl telefone-service -am -DskipTests package
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/telefone-service/target/*.jar app.jar
ENTRYPOINT ["java","-jar","app.jar"]
