FROM node:20-alpine AS myapp
WORKDIR /myapp
COPY myapp/package*.json ./
RUN npm install
COPY myapp/ ./
RUN npm run build

FROM maven:3.9.8-eclipse-temurin-21 AS football
WORKDIR /app
COPY football/pom.xml football/mvnw football/.mvn ./football/
COPY football/src ./football/src
COPY --from=myapp /myapp/build ./football/src/main/resources/static

WORKDIR /app/football
RUN mvn -f ./pom.xml clean package

FROM eclipse-temurin:21
COPY --from=football /app/football/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]


# FROM maven:3.9.8-eclipse-temurin-21 AS build
# WORKDIR /home/app
# COPY football/src ./src
# COPY football/pom.xml .
# RUN mvn -f ./pom.xml clean package
#
# FROM eclipse-temurin:21
# COPY --from=build /home/app/target/*.jar /home/app/app.jar
# EXPOSE 8080
# ENTRYPOINT ["java","-jar","/home/app/app.jar"]

# FROM eclipse-temurin:21
# WORKDIR /app
#
# COPY target/*.jar /app/football.jar
# VOLUME ["/data"]
# EXPOSE 8080
# ENTRYPOINT ["java","-jar","/app/football.jar"]


