package com.example.pizzeria.repositories.row_mappers;

import com.example.pizzeria.models.Cliente;
import com.example.pizzeria.models.Ordine;
import com.example.pizzeria.models.TipoOrdine;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class OrdineRowMapper implements RowMapper<Ordine> {


        public Ordine mapRow(ResultSet rs, int rowNum) throws SQLException {
            Ordine o = new Ordine();
            o.setId(rs.getInt("id"));
            o.setTipoOrdine(TipoOrdine.valueOf(rs.getString("tipo_ordine")));
            o.setTotaleOrdine(rs.getDouble("totale"));

            Cliente c = new Cliente();
            c.setId(rs.getInt("cliente_id"));
            o.setCliente(c);

            return o;
        }
}
