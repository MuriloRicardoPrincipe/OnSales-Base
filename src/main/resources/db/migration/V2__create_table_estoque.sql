CREATE TABLE estoque (
    id BINARY(16) NOT NULL,
    produto_id BINARY(16) NOT NULL,
    quantidade INT NOT NULL DEFAULT 0,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    criacao DATETIME NOT NULL,
    atualizado DATETIME NOT NULL,
    PRIMARY KEY (id),

    CONSTRAINT uk_estoque_produto UNIQUE (produto_id),

    CONSTRAINT fk_estoque_produto
        FOREIGN KEY (produto_id)
        REFERENCES produto(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);