FROM maven:3.9.6-eclipse-temurin-17-alpine AS build
WORKDIR /app
COPY . .
ARG MODULE
RUN mvn clean package -pl ${MODULE} -am -DskipTests

FROM eclipse-temurin:17-jre-alpine
ARG MODULE
VOLUME /tmp
COPY --from=build /app/${MODULE}/target/*.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
