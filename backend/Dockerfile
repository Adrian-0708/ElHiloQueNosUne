# Imagen del backend para producción (Render, ver GUIA.md, sección 12).
# Probarla en tu ordenador:  docker build -t jerseys-backend .

# ----- 1. Compilar -----
FROM eclipse-temurin:21-jdk AS compilar
WORKDIR /app
# Primero solo el pom.xml: si no cambian las librerías, Docker no las vuelve a descargar
COPY .mvn .mvn
COPY mvnw pom.xml ./
RUN sh mvnw -B -ntp dependency:go-offline
COPY src src
# Los tests necesitan Docker (Testcontainers): los pasa GitHub Actions, no esta imagen
RUN sh mvnw -B -ntp package -DskipTests && mv target/*.jar app.jar

# ----- 2. Ejecutar -----
# No uséis una imagen "alpine": OpenCV (detección de caras y de fotos inapropiadas) no funciona en Alpine
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=compilar /app/app.jar app.jar
# Menos memoria reservada por cada hilo en la parte nativa (OpenCV)
ENV MALLOC_ARENA_MAX=2
EXPOSE 8080
# Java usa como mucho la mitad de la memoria: la otra mitad es para OpenCV y la propia máquina virtual
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=50", "-XX:+ExitOnOutOfMemoryError", "-jar", "app.jar"]
