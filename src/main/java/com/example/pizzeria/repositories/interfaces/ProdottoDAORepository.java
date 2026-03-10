package com.example.pizzeria.repositories.interfaces;

import com.example.pizzeria.models.Prodotto;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface ProdottoDAORepository {
    public Prodotto findProdotto(int id);
    public void updateProdotto(Prodotto p);
    public List<Prodotto> findAllProdotti();
    public void deleteProdotto(Prodotto p);
    public void createProdotto(Prodotto p);
}
