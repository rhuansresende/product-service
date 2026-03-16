# syntax=docker/dockerfile:1

# -------- Etapa 1: Build --------
FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /build

# Copia apenas o pom primeiro (melhor uso do cache)
COPY pom.xml .

# Baixa dependências e usa cache do Maven
RUN --mount=type=cache,target=/root/.m2 \
    mvn -B -e -DskipTests dependency:go-offline

# Copia o restante do projeto
COPY src ./src

# Compila usando o cache
RUN --mount=type=cache,target=/root/.m2 \
    mvn clean package -DskipTests -Pdocker


# -------- Etapa 2: Runtime --------
FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY --from=build /build/target/*.jar app.jar

ENV SPRING_PROFILES_ACTIVE=docker

EXPOSE 8081

ENTRYPOINT ["java","-jar","/app/app.jar"]