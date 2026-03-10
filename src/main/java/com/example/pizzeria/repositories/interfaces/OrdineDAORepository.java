package com.example.pizzeria.repositories.interfaces;

import com.example.pizzeria.models.Ordine;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface OrdineDAORepository {

        public Ordine findOrdine(int id);
        public void updateOrdine(Ordine o);
        public List<Ordine> findAllOrdini();
        public void deleteOrdine(Ordine o);
        public void createOrdine(Ordine o);

}
