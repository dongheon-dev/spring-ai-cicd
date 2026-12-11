FROM maven:3.9-amazoncorretto-25 AS build
WORKDIR /src
COPY pom.xml .
COPY src ./src
RUN mvn -B clean package -DskipTests
FROM amazoncorretto:25
WORKDIR /app
COPY --from=build /src/target/SpringBoot12-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
