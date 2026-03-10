package com.example.pizzeria.repositories;

import com.example.pizzeria.models.Drink;
import com.example.pizzeria.models.Pizza;
import com.example.pizzeria.models.Prodotto;
import com.example.pizzeria.repositories.interfaces.ProdottoDAORepository;
import com.example.pizzeria.repositories.row_mappers.ProdottoRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProdottoDAO implements ProdottoDAORepository {
    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public Prodotto findProdotto(int id) {
        String sql = "SELECT * FROM prodotti WHERE id= ?";
        return jdbcTemplate.queryForObject(sql, new ProdottoRowMapper(), id);
    }


    @Override
    public List<Prodotto> findAllProdotti() {
        String sql = "SELECT * FROM prodotti";
        return jdbcTemplate.query(sql, new ProdottoRowMapper());
    }

    @Override
    public void deleteProdotto(Prodotto p) {
        String sql = "DELETE FROM prodotti where id=?";
        jdbcTemplate.update(sql, p.getId());
    }

    @Override
    public void updateProdotto(Prodotto p) {
        if (p instanceof Pizza pizza) {
            String sql = "UPDATE prodotti SET nome = ?, prezzo = ?, ingredienti = ?, tipo = 0 WHERE id = ?";
            String ingredienti = String.join(",", pizza.getIngredienti());
            jdbcTemplate.update(sql, p.getNome(), p.getPrezzo(), ingredienti, p.getId());
        } else if (p instanceof Drink drink) {
            String sql = "UPDATE prodotti SET nome = ?, prezzo = ?, gradazione = ?, tipo = 1 WHERE id = ?";
            jdbcTemplate.update(sql, p.getNome(), p.getPrezzo(), drink.getGradazione(), p.getId());
        }
    }

    @Override
    public void createProdotto(Prodotto p) {
        if (p instanceof Pizza pizza) {
            // Aggiunta colonna 'tipo' = 0 per Pizza
            String sql = "INSERT INTO prodotti (nome, prezzo, ingredienti, tipo) VALUES (?, ?, ?, 0)";
            String ingredienti = String.join(",", pizza.getIngredienti());
            jdbcTemplate.update(sql, p.getNome(), p.getPrezzo(), ingredienti);
        } else if (p instanceof Drink drink) {
            // Aggiunta colonna 'tipo' = 1 per Drink
            String sql = "INSERT INTO prodotti (nome, prezzo, gradazione, tipo) VALUES (?, ?, ?, 1)";
            jdbcTemplate.update(sql, p.getNome(), p.getPrezzo(), drink.getGradazione());
        }
    }
}
