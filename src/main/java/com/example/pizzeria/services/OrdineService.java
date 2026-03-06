package com.example.pizzeria.services;

import com.example.pizzeria.classes.Cliente;
import com.example.pizzeria.classes.Ordine;
import com.example.pizzeria.classes.Prodotto;
import com.example.pizzeria.classes.TipoOrdine;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrdineService {

    private static Long count= 1L;
    private List<Ordine> ordini = new ArrayList<>();

    @Value("${pizzeria.costo-coperto}")
    private double costoCoperto;
    @Value("${pizzeria.costo-consegna}")
    private double costoConsegna;

    public void creaOrdine(Cliente cliente, List<Prodotto> prodotti, TipoOrdine tipoOrdine){

        Ordine o = new Ordine(count++, cliente, prodotti, totaleOrdine(prodotti, tipoOrdine), tipoOrdine);
        this.ordini.add(o);
    }

    public void stampaOrdini(){
        ordini.forEach(System.out::println);
    }

    public double checkTipoOrdine(TipoOrdine tipoOrdine){
        return switch (tipoOrdine){
            case AL_TAVOLO -> costoCoperto;
            case TAKE_AWAY -> costoConsegna;
            case CONSEGNA -> 0.0;
        };
    }

    public double totaleOrdine(List<Prodotto> p, TipoOrdine tipoOrdine){
        return   p.stream().mapToDouble(Prodotto::getPrezzo).sum() + checkTipoOrdine(tipoOrdine);
    }

}
