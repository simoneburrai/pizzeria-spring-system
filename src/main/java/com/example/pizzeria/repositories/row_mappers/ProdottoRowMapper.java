package com.example.pizzeria.repositories.row_mappers;

import com.example.pizzeria.models.Cliente;
import com.example.pizzeria.models.Drink;
import com.example.pizzeria.models.Pizza;
import com.example.pizzeria.models.Prodotto;
import org.jspecify.annotations.Nullable;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ProdottoRowMapper implements RowMapper<Prodotto> {
    @Override
    public @Nullable Prodotto mapRow(ResultSet rs, int rowNum) throws SQLException {
        Prodotto p;

        if(rs.getInt("tipo") == 0){
           p = new Pizza();
        }else {
           p = new Drink();
        }
        p.setId(rs.getInt("id"));
        p.setNome(rs.getString("nome"));
        p.setPrezzo(rs.getDouble("prezzo"));
        if(p instanceof Pizza){
            ((Pizza) p).setIngredienti(List.of(rs.getString("ingredienti").split(",")));
        }
        if(p instanceof Drink){
            ((Drink) p).setGradazione(rs.getDouble(
                    "gradazione"
            ));
        }
        return p;
    }
}
