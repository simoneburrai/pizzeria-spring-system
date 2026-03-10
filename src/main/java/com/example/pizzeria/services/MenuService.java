package com.example.pizzeria.services;

import com.example.pizzeria.models.Drink;
import com.example.pizzeria.models.Pizza;
import com.example.pizzeria.repositories.ProdottoDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuService {

    private String nome;

    @Autowired private ProdottoDAO prodottoDAO;
    @Autowired  private List<Pizza> pizze;
    @Autowired  private List<Drink> drinks;

    public List<Pizza> getPizze() {
        // Legge dal DB e filtra per Pizze
        return prodottoDAO.findAllProdotti().stream()
                .filter(p -> p instanceof Pizza)
                .map(p -> (Pizza) p)
                .toList();
    }

    public List<Drink> getDrinks() {
        // Legge dal DB e filtra per Pizze
        return prodottoDAO.findAllProdotti().stream()
                .filter(p -> p instanceof Drink)
                .map(p -> (Drink) p)
                .toList();
    }

    public void inizializzaDatabase() {
        if (prodottoDAO.findAllProdotti().isEmpty()) {
            pizze.forEach(prodottoDAO::createProdotto);
            drinks.forEach(prodottoDAO::createProdotto);
        }
    }



    public void stampaMenu() {
        System.out.println("-------------");
        System.out.println("--- MENU: " + this.nome + " ---");

        System.out.println("PIZZE ---");
        this.pizze.forEach(p -> {
            System.out.println("Nome: " + p.getNome());

            System.out.print("Ingredienti: ( ");
            System.out.print(String.join(", ", p.getIngredienti()));
            System.out.println(" )");

            System.out.println("Prezzo: € " + p.getPrezzo());
            System.out.println("---");
        });

        System.out.println("DRINK ---");
        this.drinks.forEach(d ->
                System.out.println("Drink: " + d.getNome() +
                        " | Gradazione: " + d.getGradazione() + "%" +
                        " | Prezzo: € " + d.getPrezzo())
        );
    }
}
