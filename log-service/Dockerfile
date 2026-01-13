# Estágio 1: Build (Compilação)
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# 1. Copia o pom.xml para baixar as dependências primeiro (otimiza o tempo de build)
COPY pom.xml .
RUN mvn dependency:go-offline

# 2. Copia a pasta src e compila o projeto gerando o .jar
COPY src ./src
RUN mvn clean package -DskipTests

# Estágio 2: Runtime (Execução)
FROM eclipse-temurin:17-jre
WORKDIR /app

# 3. Copia apenas o arquivo .jar que foi gerado no estágio de build
COPY --from=build /app/target/*.jar app.jar

# 4. Comando para rodar a aplicação
ENTRYPOINT ["java", "-jar", "app.jar"]