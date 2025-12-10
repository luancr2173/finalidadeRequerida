-- ============================================
-- SCHEMA SQL - Finalidade Requerida
-- Para usar com Neon PostgreSQL
-- ============================================

-- Criar tabela finalidade_requerida
CREATE TABLE IF NOT EXISTS finalidade_requerida (
    id SERIAL PRIMARY KEY,
    finalidade VARCHAR(255) NOT NULL,
    subfinalidade VARCHAR(255) NOT NULL,
    quantidade INTEGER NOT NULL,
    consumo NUMERIC(10, 2) NOT NULL,

    -- total calculado automaticamente
    total NUMERIC(10, 2) GENERATED ALWAYS AS (quantidade * consumo) STORED,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Índices para acelerar buscas por finalidade e subfinalidade
CREATE INDEX IF NOT EXISTS idx_finalidade 
ON finalidade_requerida(finalidade);

CREATE INDEX IF NOT EXISTS idx_subfinalidade 
ON finalidade_requerida(subfinalidade);

-- Dados de exemplo (opcional)
-- INSERT INTO finalidade_requerida (finalidade, subfinalidade, quantidade, consumo) 
-- VALUES ('Água', 'Consumo Humano', 100, 2.50);
