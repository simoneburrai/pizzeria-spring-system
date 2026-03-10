package com.example.pizzeria.repositories.interfaces;

import com.example.pizzeria.models.Cliente;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface ClienteDAORepository {
    public Cliente findCliente(int id);
    public void updateCliente(Cliente c);
    public List<Cliente> findAllClienti();
    public void deleteCliente(Cliente c);
    public void createCliente(Cliente c);
   public Cliente findByTelefono(String numeroTelefono);
}
