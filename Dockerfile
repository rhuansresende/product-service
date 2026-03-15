# Etapa 1 — build do projeto
FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /build

# Copia apenas o pom primeiro (melhora cache do docker)
COPY pom.xml .

RUN mvn -B -q -e -DskipTests dependency:go-offline

# Copia o código
COPY src ./src

# Compila o projeto
RUN --mount=type=cache,target=/root/.m2 mvn clean package -DskipTests -Pdocker


# Etapa 2 — imagem final
FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY --from=build /build/target/*.jar app.jar

ENV SPRING_PROFILES_ACTIVE=docker

EXPOSE 8081

ENTRYPOINT ["java","-jar","/app/app.jar"]