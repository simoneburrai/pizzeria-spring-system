package com.example.pizzeria.runners;

import com.example.pizzeria.classes.*;
import com.example.pizzeria.services.MenuService;
import com.example.pizzeria.services.OrdineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PizzeriaRunner implements CommandLineRunner {

    @Autowired MenuService menuService;
    @Autowired OrdineService ordineService;
    @Override
    public void run(String... args) throws Exception {
        Cliente c1 = new Cliente("Giovanni", "7896342152");
        Cliente c2 = new Cliente("Andrea", "75958308939");
        List<Pizza> pizzeDisponibili = menuService.getPizze();
        List<Drink> drinkList = menuService.getDrinks();

        ordineService.creaOrdine(c1,List.of(pizzeDisponibili.get(0), pizzeDisponibili.get(2), drinkList.get(4)), TipoOrdine.AL_TAVOLO);
        ordineService.creaOrdine(c2,List.of(pizzeDisponibili.get(1), pizzeDisponibili.get(4), drinkList.get(3), drinkList.get(8)), TipoOrdine.CONSEGNA);
        ordineService.creaOrdine(c1,List.of(pizzeDisponibili.get(1), pizzeDisponibili.get(6), drinkList.get(5), drinkList.get(7)), TipoOrdine.TAKE_AWAY);
        ordineService.creaOrdine(c2,List.of(pizzeDisponibili.get(3), pizzeDisponibili.get(9), drinkList.get(3), drinkList.get(4), drinkList.get(1)),TipoOrdine.AL_TAVOLO);

        ordineService.stampaOrdini();

    }
}
