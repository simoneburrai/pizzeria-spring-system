package com.example.pizzeria.repositories;

import com.example.pizzeria.models.Cliente;
import com.example.pizzeria.repositories.interfaces.ClienteDAORepository;
import com.example.pizzeria.repositories.row_mappers.ClienteRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ClienteDAO implements ClienteDAORepository {

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public Cliente findCliente(int id) {
        String sql = "SELECT * FROM clienti WHERE id= ?";
        return jdbcTemplate.queryForObject(sql, new ClienteRowMapper(), id);
    }

    @Override
    public void updateCliente(Cliente c) {
        String sql = "UPDATE clienti SET " + "nome=?, telefono=? WHERE id=?";
        jdbcTemplate.update(sql, c.getNome(), c.getNumeroTelefono(), c.getId());
    }

    @Override
    public List<Cliente> findAllClienti() {
        String sql = "SELECT * FROM clienti";
        return jdbcTemplate.query(sql, new ClienteRowMapper());
    }

    @Override
    public void deleteCliente(Cliente c) {
        String sql = "DELETE FROM clienti where id=?";
        jdbcTemplate.update(sql, c.getId());
    }

    @Override
    public void createCliente(Cliente c) {
        String sql = "INSERT INTO clienti (nome, telefono) " +
                "VALUES (?, ?)";

        jdbcTemplate.update(sql, c.getNome(), c.getNumeroTelefono());
    }

    @Override
    public Cliente findByTelefono(String telefono) {
        String sql = "SELECT * FROM clienti WHERE telefono = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new ClienteRowMapper(), telefono);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }
}
