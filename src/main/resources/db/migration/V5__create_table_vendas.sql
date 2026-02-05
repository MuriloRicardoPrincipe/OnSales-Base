CREATE TABLE venda (
    id BINARY(16) NOT NULL,
    cliente_id BINARY(16) NOT NULL,
    total DECIMAL(15,2) NOT NULL,
    criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    atualizado TIMESTAMP
        DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
        NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_venda_cliente
        FOREIGN KEY (cliente_id)
        REFERENCES cliente(id)
        ON DELETE RESTRICT
) ENGINE=InnoDB;

CREATE TABLE venda_item (
    id BINARY(16) NOT NULL,
    venda_id BINARY(16) NOT NULL,
    produto_id BINARY(16) NOT NULL,
    quantidade INT NOT NULL DEFAULT 0,
    total DECIMAL(15,2) NOT NULL,
    criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    atualizado TIMESTAMP
        DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
        NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_venda
        FOREIGN KEY (venda_id)
        REFERENCES venda(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_venda_produto
        FOREIGN KEY (produto_id)
        REFERENCES produto(id)
        ON DELETE RESTRICT
) ENGINE=InnoDB;