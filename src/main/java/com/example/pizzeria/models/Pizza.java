package com.example.pizzeria.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Pizza extends Prodotto{
    private List<String> ingredienti;

    public Pizza(int id, String nome,  List<String> ingredienti, double prezzo) {
        super(id, nome, prezzo);
        this.ingredienti = ingredienti;
    }

    public Pizza(String nome,  List<String> ingredienti, double prezzo) {
        super(nome, prezzo);
        this.ingredienti = ingredienti;
    }

    @Override
    public String toString() {
        return "Pizza: " + super.getNome() + ", Ingredienti: " + this.ingredienti + ", Prezzo: € " + String.format("%.2f", super.getPrezzo());
    }
}
