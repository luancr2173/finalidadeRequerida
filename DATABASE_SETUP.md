# Finalidade Requerida - Setup do Banco de Dados

## 🚀 Executar SQL no Neon

### Opção 1: Console Web do Neon (Recomendado)
1. Acesse: [https://console.neon.tech/](https://console.neon.tech/)
2. Faça login com suas credenciais
3. Selecione seu projeto
4. Vá para **SQL Editor**
5. Copie o conteúdo de `schema.sql`
6. Cole no editor
7. Clique em **Execute**

### Opção 2: Via psql (linha de comando)
```bash
# Configure as variáveis
export NEON_HOST="ep-sparkling-lab-ac8bvk3r-pooler.sa-east-1.aws.neon.tech"
export NEON_USER="neondb_owner"
export NEON_PASSWORD="npg_aIfK4ozhu0rM"
export NEON_DB="neondb"

# Execute o schema
psql -h $NEON_HOST -U $NEON_USER -d $NEON_DB -f schema.sql -W
```

### Opção 3: Via psql interativo
```bash
psql -h ep-sparkling-lab-ac8bvk3r-pooler.sa-east-1.aws.neon.tech \
     -U neondb_owner \
     -d neondb
```

Depois, dentro do psql:
```sql
\i schema.sql
```

---

## 🛠️ Executar a Aplicação

### Com variáveis de ambiente (MAIS SEGURO):
```bash
export DB_URL="jdbc:postgresql://ep-sparkling-lab-ac8bvk3r-pooler.sa-east-1.aws.neon.tech/neondb?sslmode=require"
export DB_USER="neondb_owner"
export DB_PASSWORD="npg_aIfK4ozhu0rM"

mvn clean javafx:run
```

### Inline (tudo em um comando):
```bash
DB_URL="jdbc:postgresql://ep-sparkling-lab-ac8bvk3r-pooler.sa-east-1.aws.neon.tech/neondb?sslmode=require" \
DB_USER="neondb_owner" \
DB_PASSWORD="npg_aIfK4ozhu0rM" \
mvn clean javafx:run
```

---

## 📋 Estrutura da Tabela

| Coluna | Tipo | Descrição |
|--------|------|-----------|
| `id` | SERIAL | Chave primária (auto-incrementada) |
| `finalidade` | VARCHAR(255) | Nome da finalidade |
| `subfinalidade` | VARCHAR(255) | Nome da subfinalidade |
| `quantidade` | INTEGER | Quantidade |
| `consumo` | NUMERIC(10,2) | Valor de consumo por unidade |
| `total` | NUMERIC(10,2) | **Calculado automaticamente** (quantidade × consumo) |
| `created_at` | TIMESTAMP | Data e hora de criação |

---

## ⚠️ Notas Importantes

- ✅ **NÃO** insira manualmente o campo `total` — o Postgres calcula automaticamente
- ✅ **NÃO** insira `created_at` — ele usa o timestamp atual automaticamente
- ✅ A senha é armazenada no código apenas para desenvolvimento — em produção, use variáveis de ambiente
- ✅ Índices criados automaticamente para acelerar buscas

---

## 🔗 URLs Úteis

- **Neon Console**: https://console.neon.tech/
- **Documentação SQL**: https://www.postgresql.org/docs/

