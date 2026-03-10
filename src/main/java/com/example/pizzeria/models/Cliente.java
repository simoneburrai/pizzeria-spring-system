package com.example.pizzeria.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data

public class Cliente {
    private int id;
    private String nome;
    private String numeroTelefono;

    public Cliente(String nome, String numeroTelefono) {
        this.nome = nome;
        this.numeroTelefono = numeroTelefono;
    }
}
