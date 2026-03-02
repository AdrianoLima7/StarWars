CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE rebelde (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    idade INTEGER NOT NULL,
    genero VARCHAR(20) NOT NULL,

    base_nome VARCHAR(100),
    base_latitude DOUBLE PRECISION,
    base_longitude DOUBLE PRECISION,

    arma INTEGER DEFAULT 0,
    municao INTEGER DEFAULT 0,
    agua INTEGER DEFAULT 0,
    comida INTEGER DEFAULT 0,

    traidor BOOLEAN DEFAULT FALSE,
    denuncias INTEGER DEFAULT 0
);