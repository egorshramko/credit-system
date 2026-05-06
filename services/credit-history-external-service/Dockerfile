#Сборка сервиса
FROM eclipse-temurin:21-jdk AS build
WORKDIR /external-service
COPY . .

#Аргументы сборки
ARG DB_URL
ENV DB_URL=$DB_URL

RUN ./mvnw -DskipTests package

#Запуск сервиса
FROM eclipse-temurin:21-jdk
WORKDIR /external-service
COPY --from=build /external-service/target/*.jar service.jar

ENTRYPOINT ["java", "-jar", "service.jar"]

