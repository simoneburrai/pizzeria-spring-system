package com.example.pizzeria.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Drink extends Prodotto{
    private double gradazione;

    public Drink(int id, String nome, double gradazione, double prezzo){
        super(id, nome, prezzo);
        this.gradazione = gradazione;
    }

    public Drink(String nome, double gradazione, double prezzo){
        super(nome, prezzo);
        this.gradazione = gradazione;
    }

    @Override
    public String toString() {
        return "Drink: " + super.getNome() + ", grad. alcolica: " + String.format("%.2f", gradazione) + "%" + ", Prezzo: € " + String.format("%.2f", super.getPrezzo());
    }
}
