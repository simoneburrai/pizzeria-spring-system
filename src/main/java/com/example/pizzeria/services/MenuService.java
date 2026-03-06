package com.example.pizzeria.services;

import com.example.pizzeria.classes.Drink;
import com.example.pizzeria.classes.Pizza;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MenuService {

    private String nome;
    @Getter
    @Autowired  private List<Pizza> pizze = new ArrayList<>();
    @Getter
    @Autowired  private List<Drink> drinks = new ArrayList<>();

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
