package com.example.pizzeria.repositories;

import com.example.pizzeria.models.Cliente;
import com.example.pizzeria.models.Ordine;
import com.example.pizzeria.models.Prodotto;
import com.example.pizzeria.repositories.interfaces.ClienteDAORepository;
import com.example.pizzeria.repositories.interfaces.OrdineDAORepository;
import com.example.pizzeria.repositories.row_mappers.ClienteRowMapper;
import com.example.pizzeria.repositories.row_mappers.OrdineRowMapper;
import com.example.pizzeria.repositories.row_mappers.ProdottoRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class OrdineDAO implements OrdineDAORepository {

    @Autowired
    JdbcTemplate jdbcTemplate;


        @Override
        public Ordine findOrdine(int id) {
            String sql = "SELECT * FROM ordini WHERE id= ?";
            return jdbcTemplate.queryForObject(sql, new OrdineRowMapper(), id);
        }



        @Override
        public List<Ordine> findAllOrdini() {
            String sql = "SELECT * FROM ordini";
            return jdbcTemplate.query(sql, new OrdineRowMapper());
        }

        @Override
        public void deleteOrdine(Ordine o) {
            String sql = "DELETE FROM ordini where id=?";
            jdbcTemplate.update(sql, o.getId());
        }

    @Override
    public void updateOrdine(Ordine o) {
        // 1. Aggiorniamo i dati della tabella 'ordini'
        String sql1 = "UPDATE ordini SET tipo_ordine = ?, totale = ? WHERE id = ?";
        jdbcTemplate.update(sql1, o.getTipoOrdine(), o.getTotaleOrdine(), o.getId());

        // 2. Per i prodotti, solitamente si cancellano i vecchi legami e si reinseriscono
        String sqlDeleteProdotti = "DELETE FROM ordini_prodotti WHERE ordine_id = ?";
        jdbcTemplate.update(sqlDeleteProdotti, o.getId());

        String sqlInsertProdotti = "INSERT INTO ordini_prodotti (ordine_id, prodotto_id) VALUES (?, ?)";
        for (Prodotto p : o.getProdotti()) {
            jdbcTemplate.update(sqlInsertProdotti, o.getId(), p.getId());
        }
    }

    @Override
    public void createOrdine(Ordine o) {
        String sqlOrdine = "INSERT INTO ordini (tipo_ordine, cliente_id, totale) VALUES (?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sqlOrdine, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, String.valueOf(o.getTipoOrdine()));
            ps.setInt(2, o.getCliente().getId());
            ps.setDouble(3, o.getTotaleOrdine());
            return ps;
        }, keyHolder);


        Number key = keyHolder.getKey();
        if (key != null) {
            int nuovoOrdineId = key.intValue();
            o.setId(nuovoOrdineId);

            String sqlPonte = "INSERT INTO ordini_prodotti (ordine_id, prodotto_id) VALUES (?, ?)";
            for (Prodotto p : o.getProdotti()) {
                jdbcTemplate.update(sqlPonte, nuovoOrdineId, p.getId());
            }
        }
    }

    public List<Prodotto> prodottiOrdine(int ordine_id) {

        String sql = "SELECT p.* " +
                "FROM prodotti p " +
                "INNER JOIN ordini_prodotti op ON p.id = op.prodotto_id " +
                "WHERE op.ordine_id = ?";

        return jdbcTemplate.query(sql, new ProdottoRowMapper(), ordine_id);
    }



}
