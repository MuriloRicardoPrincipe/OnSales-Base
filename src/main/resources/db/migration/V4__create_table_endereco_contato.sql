CREATE TABLE endereco (
    id BINARY(16) NOT NULL,
    cliente_id BINARY(16) NOT NULL,
    rua VARCHAR(255) NOT NULL,
    numero VARCHAR(20),
    complemento VARCHAR(100),
    bairro VARCHAR(100),
    cidade VARCHAR(100) NOT NULL,
    estado CHAR(2) NOT NULL,
    cep VARCHAR(20),
    PRIMARY KEY (id),
    CONSTRAINT fk_endereco_cliente
        FOREIGN KEY (cliente_id) REFERENCES cliente(id)
        ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE contato (
    id BINARY(16) NOT NULL,
    cliente_id BINARY(16) NOT NULL,
    telefone VARCHAR(20),
    email VARCHAR(150),
    celular VARCHAR(20),
    PRIMARY KEY (id),
    CONSTRAINT fk_contato_cliente
        FOREIGN KEY (cliente_id) REFERENCES cliente(id)
        ON DELETE CASCADE ON UPDATE CASCADE
);
