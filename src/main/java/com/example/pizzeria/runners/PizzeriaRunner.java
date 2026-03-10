package com.example.pizzeria.runners;

import com.example.pizzeria.models.*;
import com.example.pizzeria.repositories.ClienteDAO;
import com.example.pizzeria.services.MenuService;
import com.example.pizzeria.services.OrdineService;
import com.example.pizzeria.utils.ClientiGenerator;
import com.github.javafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PizzeriaRunner implements CommandLineRunner {

    @Autowired private MenuService menuService;
    @Autowired private OrdineService ordineService;
    @Autowired private ClienteDAO clienteDAO;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== STARTUP PIZZERIA ===");


        menuService.inizializzaDatabase();


        if (clienteDAO.findAllClienti().isEmpty()) {
            System.out.println("Generazione clienti di test...");
            for (int i = 0; i < 10; i++) {
                clienteDAO.createCliente(ClientiGenerator.create());
            }
        }

        List<Cliente> clienti = clienteDAO.findAllClienti();
        List<Pizza> pizze = menuService.getPizze();
        List<Drink> drinks = menuService.getDrinks();


        System.out.println("Simulazione ordini in corso...");
        Faker faker = new Faker();

        for (int i = 0; i < 5; i++) {

            Cliente randomCliente = clienti.get(faker.random().nextInt(clienti.size()));


            List<Prodotto> carrello = new ArrayList<>();
            carrello.add(pizze.get(faker.random().nextInt(pizze.size()))); // Almeno una pizza
            carrello.add(drinks.get(faker.random().nextInt(drinks.size()))); // Un drink

            if (faker.bool().bool()) {
                carrello.add(pizze.get(faker.random().nextInt(pizze.size())));
            }


            TipoOrdine tipo = TipoOrdine.values()[faker.random().nextInt(TipoOrdine.values().length)];

            ordineService.creaOrdine(randomCliente, carrello, tipo);
        }

        // 5. Report Finale
        System.out.println("=== REPORT SERATA ===");
        ordineService.stampaOrdini();
    }
}
