package com.example.pizzeria.classes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public abstract class Prodotto {
    private String nome;
    private double prezzo;

}
