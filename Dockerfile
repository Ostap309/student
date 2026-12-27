# ---- Этап 1: сборка ----
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Сначала копируем только pom.xml и качаем зависимости:
# этот слой закэшируется, и при правке кода Maven не будет
# перекачивать все зависимости заново
COPY pom.xml .
RUN mvn -B dependency:go-offline

# Теперь код — меняется часто
COPY src ./src
RUN mvn -B clean package -DskipTests

# ---- Этап 2: запуск ----
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]