package com.example.pizzeria.utils;

import com.example.pizzeria.models.Cliente;
import com.github.javafaker.Faker;

import java.util.Locale;

public class ClientiGenerator {

    private static Faker faker = new Faker(Locale.ITALIAN);
    public static Cliente create(){
        String nome = faker.name().fullName();
        String telefono = faker.phoneNumber().cellPhone();

        return new Cliente(nome, telefono);
    }
}
