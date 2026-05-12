#!/bin/bash
# =====================================================
# SCRIPT DE CONSTRUCCIÓN Y EJECUCIÓN
# =====================================================
#
# Este script automatiza la construcción y ejecución
# de la API con Docker
#
# Autor: Andres Felipe Corzo Angarita
# =====================================================

set -e

# Colores para output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

echo "========================================="
echo "  GESTOR EMPRESARIAL API"
echo "  Construcción y despliegue con Docker"
echo "========================================="

# Obtener el directorio del script
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_DIR="$(dirname "$SCRIPT_DIR")"

# Verificar Docker
echo "[1/5] Verificando Docker..."
if ! command -v docker &> /dev/null; then
    echo -e "${RED}❌ Docker no está instalado. Por favor instale Docker.${NC}"
    exit 1
fi
echo -e "${GREEN}✅ Docker encontrado${NC}"

# Verificar Docker Compose
echo "[2/5] Verificando Docker Compose..."
if ! command -v docker-compose &> /dev/null; then
    echo -e "${YELLOW}⚠️  Docker Compose no encontrado, usando 'docker compose'${NC}"
    COMPOSE_CMD="docker compose"
else
    COMPOSE_CMD="docker-compose"
fi
echo -e "${GREEN}✅ Docker Compose disponible${NC}"

# Limpiar contenedores anteriores
echo "[3/5] Limpiando contenedores anteriores..."
cd "$SCRIPT_DIR"
$COMPOSE_CMD down -v 2>/dev/null || true
echo -e "${GREEN}✅ Limpieza completada${NC}"

# Construir imágenes
echo "[4/5] Construyendo imágenes Docker..."
$COMPOSE_CMD build --no-cache
echo -e "${GREEN}✅ Imágenes construidas${NC}"

# Ejecutar contenedores
echo "[5/5] Iniciando contenedores..."
$COMPOSE_CMD up -d

echo ""
echo "========================================="
echo -e "${GREEN}✅ DESPLIEGUE COMPLETADO${NC}"
echo "========================================="
echo ""
echo "  Servicios disponibles:"
echo "  📊 API: http://localhost:8080"
echo "  🗄️  MySQL: localhost:3306"
echo "  🐘 PHPMyAdmin: http://localhost:8081 (perfil dev)"
echo ""
echo "  Comandos útiles:"
echo "  - Ver logs: docker-compose logs -f api"
echo "  - Detener: docker-compose down"
echo "  - Reiniciar: docker-compose restart"
echo "========================================="