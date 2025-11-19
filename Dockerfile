# Usa una imagen base de Java compatible (ej. Java 17 o 21)
FROM eclipse-temurin:21-jre-alpine

# El JAR será construido por Maven/Gradle en la máquina local
ARG JAR_FILE=target/*.jar

# Copia el archivo JAR de la compilación al contenedor
COPY ${JAR_FILE} app.jar

# Define el punto de entrada para ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "/app.jar"]