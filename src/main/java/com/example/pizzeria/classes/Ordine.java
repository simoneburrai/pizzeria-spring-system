package com.example.pizzeria.classes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Ordine {

    private Long id;
    private Cliente cliente;
    private List<Prodotto> prodotti;
    private double totaleOrdine;
    private TipoOrdine tipoOrdine;

    @Override
    public String toString() {
        StringBuilder string = new StringBuilder("ORDINE N. " + id + ", Cliente: " + this.cliente.getNome() + "\nPRODOTTI ORDINATI: ");
        for(Prodotto p: prodotti){
            String stringToAppend = "\n" + p + ";";
            string.append(stringToAppend);
        }
        string.append("\nTIPOLOGIA ORDINE: ").append(tipoOrdine);
        string.append("\nTOTALE ORDINE (inclusi costi servizio): € ").append(totaleOrdine);
        return string.toString();
    }


}
