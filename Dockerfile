# ============================
# 1) IMAGEN DE BUILD (MAVEN)
# ============================
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

# Copiamos el POM primero para cachear dependencias
COPY pom.xml .

RUN mvn -B dependency:go-offline

# Copiamos el código
COPY src ./src

# Build sin tests
RUN mvn -B clean package -DskipTests


# ============================
# 2) IMAGEN RUNTIME (JRE)
# ============================
FROM eclipse-temurin:17-jre

WORKDIR /app

# COPIAR EL .JAR
# Cambia el nombre del jar si es distinto en target/
COPY --from=build /app/target/bill-service-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENV SPRING_PROFILES_ACTIVE=prod
ENV JAVA_OPTS=""

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
