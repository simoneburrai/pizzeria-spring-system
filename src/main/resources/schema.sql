-- Disabilitiamo i vincoli per evitare errori durante il drop
SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS ordini_prodotti;
DROP TABLE IF EXISTS ordini;
DROP TABLE IF EXISTS prodotti;
DROP TABLE IF EXISTS clienti;
SET FOREIGN_KEY_CHECKS = 1;

CREATE TABLE clienti (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         nome VARCHAR(100) NOT NULL,
                         telefono VARCHAR(20) NOT NULL -- Aggiunta la virgola mancante qui
);

CREATE TABLE prodotti (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          nome VARCHAR(100) NOT NULL,
                          prezzo DOUBLE NOT NULL,
    -- Nota: Se nel RowMapper usi rs.getInt("tipo"),
    -- è meglio usare un TINYINT (0=PIZZA, 1=DRINK) invece di ENUM
                          tipo TINYINT NOT NULL COMMENT '0 per PIZZA, 1 per DRINK',
                          ingredienti VARCHAR(255),
                          gradazione DOUBLE
);

CREATE TABLE ordini (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        cliente_id BIGINT,
    -- Mantengo ENUM perché nel RowMapper usi TipoOrdine.valueOf(...)
                        tipo_ordine ENUM('AL_TAVOLO', 'TAKE_AWAY', 'CONSEGNA') NOT NULL,
                        totale DOUBLE,
                        CONSTRAINT fk_cliente FOREIGN KEY (cliente_id) REFERENCES clienti(id)
);

CREATE TABLE ordini_prodotti (
                                 ordine_id BIGINT,
                                 prodotto_id BIGINT,
                                 PRIMARY KEY (ordine_id, prodotto_id),
                                 CONSTRAINT fk_ordine FOREIGN KEY (ordine_id) REFERENCES ordini(id) ON DELETE CASCADE,
                                 CONSTRAINT fk_prodotto FOREIGN KEY (prodotto_id) REFERENCES prodotti(id) ON DELETE CASCADE
);