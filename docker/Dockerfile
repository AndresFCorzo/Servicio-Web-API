# =====================================================
# DOCKERFILE - GESTOR EMPRESARIAL API
# =====================================================
# 
# Este Dockerfile construye una imagen para la API de autenticación
# del sistema Gestor Empresarial Integrado.
#
# Autores: Andres Felipe Corzo Angarita

# Fecha: Mayo 2026
# =====================================================

# =====================================================
# ETAPA 1: BUILD
# =====================================================
# Usa imagen de Maven con JDK 11 para compilar el proyecto
FROM maven:3.8.4-openjdk-11-slim AS build

# Información del mantenedor
LABEL maintainer="Andres Felipe Corzo Angarita"
LABEL description="Gestor Empresarial API - Servicio de autenticación"

# Establecer directorio de trabajo
WORKDIR /app

# Copiar archivos de configuración de Maven
COPY pom.xml .
COPY src ./src

# Compilar el proyecto y empaquetar JAR
RUN mvn clean package -DskipTests

# =====================================================
# ETAPA 2: RUNTIME
# =====================================================
# Usa imagen ligera de JDK 11 para ejecutar la aplicación
FROM openjdk:11-jre-slim

# Información del mantenedor
LABEL maintainer="Andres Felipe Corzo Angarita"
LABEL description="Gestor Empresarial API - Runtime"

# Establecer directorio de trabajo
WORKDIR /app

# Crear usuario no root para seguridad
RUN addgroup --system --gid 1001 appgroup && \
    adduser --system --uid 1001 --gid 1001 appuser

# Copiar el JAR desde la etapa de build
COPY --from=build /app/target/*.jar app.jar

# Crear directorio para logs
RUN mkdir -p /app/logs && chown -R appuser:appgroup /app

# Cambiar a usuario no root
USER appuser

# Exponer el puerto de la aplicación
EXPOSE 8080

# Variables de entorno configurables
ENV JAVA_OPTS="-Xmx512m -Xms256m"
ENV SPRING_PROFILES_ACTIVE=docker
ENV DB_HOST=mysql
ENV DB_PORT=3306
ENV DB_NAME=gestor_empresarial_db
ENV DB_USERNAME=root
ENV DB_PASSWORD=root

# Punto de entrada con opciones JVM configurables
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]

# Health check para verificar que la API está funcionando
HEALTHCHECK --interval=30s --timeout=3s --start-period=60s --retries=3 \
    CMD wget --quiet --tries=1 --spider http://localhost:8080/api/auth/verify || exit 1