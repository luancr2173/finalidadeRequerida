#!/bin/bash

# Script para executar a aplicação FinalidadeRequerida com Neon PostgreSQL
# Usage: ./run.sh

set -e

# Configurações do Neon
DB_HOST="ep-sparkling-lab-ac8bvk3r-pooler.sa-east-1.aws.neon.tech"
DB_PORT="5432"
DB_NAME="neondb"
DB_USER="neondb_owner"
DB_PASSWORD="npg_aIfK4ozhu0rM"

# Construir a URL JDBC
DB_URL="jdbc:postgresql://${DB_HOST}:${DB_PORT}/${DB_NAME}?sslmode=require"

echo "🚀 Iniciando aplicação FinalidadeRequerida..."
echo "   Host: $DB_HOST"
echo "   Banco: $DB_NAME"
echo "   Usuário: $DB_USER"
echo ""

# Executar a aplicação com as variáveis de ambiente
export DB_URL="$DB_URL"
export DB_USER="$DB_USER"
export DB_PASSWORD="$DB_PASSWORD"

mvn clean javafx:run

echo "✅ Aplicação finalizada!"
