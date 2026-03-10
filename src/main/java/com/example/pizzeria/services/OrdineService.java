package com.example.pizzeria.services;

import com.example.pizzeria.models.Cliente;
import com.example.pizzeria.models.Ordine;
import com.example.pizzeria.models.Prodotto;
import com.example.pizzeria.models.TipoOrdine;
import com.example.pizzeria.repositories.ClienteDAO;
import com.example.pizzeria.repositories.OrdineDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrdineService {

    @Autowired
    private OrdineDAO ordineDAO;
    @Autowired
    private ClienteDAO clienteDAO;

    @Value("${pizzeria.costo-coperto}")
    private double costoCoperto;
    @Value("${pizzeria.costo-consegna}")
    private double costoConsegna;

    @Transactional
    public void creaOrdine(Cliente cliente, List<Prodotto> prodotti, TipoOrdine tipoOrdine) {

        Cliente clienteEsistente = clienteDAO.findByTelefono(cliente.getNumeroTelefono());

        if (clienteEsistente == null) {
            clienteDAO.createCliente(cliente);
        } else {
            cliente = clienteEsistente;
        }

        double totale = totaleOrdine(prodotti, tipoOrdine);

        Ordine o = new Ordine();
        o.setCliente(cliente);
        o.setProdotti(prodotti);
        o.setTipoOrdine(tipoOrdine);
        o.setTotaleOrdine(totale);

        ordineDAO.createOrdine(o);
    }

    public void stampaOrdini(){
        List<Ordine> ordini = ordineDAO.findAllOrdini();
        ordini.forEach(o -> {
            if (o.getCliente() != null) {
                Cliente c = clienteDAO.findCliente(o.getCliente().getId());
                o.setCliente(c);
            }
            List<Prodotto> prodotti = ordineDAO.prodottiOrdine(o.getId());
            o.setProdotti(prodotti);

            System.out.println(o);
        });
    }

    public double checkTipoOrdine(TipoOrdine tipoOrdine){
        return switch (tipoOrdine){
            case AL_TAVOLO -> costoCoperto;
            case TAKE_AWAY -> 0.0;
            case CONSEGNA -> costoConsegna;
        };
    }

    public double totaleOrdine(List<Prodotto> p, TipoOrdine tipoOrdine){
        return   p.stream().mapToDouble(Prodotto::getPrezzo).sum() + checkTipoOrdine(tipoOrdine);
    }

}
