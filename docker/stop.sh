#!/bin/bash
# =====================================================
# SCRIPT DE DETENCIÓN
# =====================================================
#
# Detiene y elimina los contenedores de la API
#
# Autor: Andres Felipe Corzo Angarita
# =====================================================

set -e

GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m'

echo "========================================="
echo "  Deteniendo Gestor Empresarial API"
echo "========================================="

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR"

# Verificar Docker Compose
if command -v docker-compose &> /dev/null; then
    COMPOSE_CMD="docker-compose"
else
    COMPOSE_CMD="docker compose"
fi

# Detener contenedores
echo "Deteniendo contenedores..."
$COMPOSE_CMD down

# Opción para eliminar volúmenes
read -p "¿Eliminar también los volúmenes de datos? (s/N): " -n 1 -r
echo
if [[ $REPLY =~ ^[Ss]$ ]]; then
    echo "Eliminando volúmenes..."
    $COMPOSE_CMD down -v
    echo -e "${GREEN}✅ Volúmenes eliminados${NC}"
fi

echo -e "${GREEN}✅ Contenedores detenidos${NC}"