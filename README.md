# 🍕 Pizzeria Spring Boot Application

Questo progetto è un'applicazione **Spring Boot** che simula la gestione del menù e degli ordini di una pizzeria. L'obiettivo dell'esercizio è dimostrare la padronanza dei concetti fondamentali di Spring, come l'Inversion of Control (IoC), la Dependency Injection, la configurazione esterna e la gestione dei Service.

---

## 🚀 Funzionalità principali

* **Menù Dinamico:** Caricamento di Pizze e Drink tramite Bean di configurazione (@Bean).
* **Gestione Ordini:** Sistema di creazione ordini con calcolo automatico del totale e assegnazione ID incrementale.
* **Configurazione Esterna:** Gestione dei costi di servizio (coperto, consegna) tramite file `application.properties`.
* **Logica di Business:** Calcolo differenziato del totale in base alla tipologia di ordine via Enum (`AL_TAVOLO`, `TAKE_AWAY`, `CONSEGNA`).
* **Output Formattato:** Visualizzazione professionale in console con prezzi in Euro (2 decimali) e dettagli tecnici (ingredienti, gradazione alcolica).

---

## 🏗️ Architettura del Progetto

Il progetto segue una **Layered Architecture** (Architettura a strati) per garantire separazione delle responsabilità e manutenibilità:



### 1. Model (`com.example.pizzeria.classes`)
Contiene le entità del dominio:
* **Prodotto**: Classe base (astratta) che definisce `nome` e `prezzo`.
* **Pizza & Drink**: Sottoclassi con attributi specifici come `ingredienti` e `gradazioneAlcolica`.
* **Ordine**: Rappresenta una comanda, contenente il cliente, la lista prodotti e il tipo di servizio.
* **TipoOrdine** (Enum): Definisce in modo tipizzato le modalità di servizio.

### 2. Configuration (`com.example.pizzeria.config`)
Definisce i componenti del menù. Grazie all'annotazione `@Configuration`, Spring istanzia questi oggetti all'avvio e li rende disponibili nell'Application Context.

### 3. Service Layer (`com.example.pizzeria.services`)
* **`MenuService`**: Espone i prodotti disponibili filtrandoli dai Bean caricati.
* **`OrdineService`**: Gestisce la persistenza in memoria degli ordini e applica le logiche di calcolo del totale, integrando i costi extra letti dalla configurazione.

### 4. Runner (`com.example.pizzeria.runners`)
Implementa `CommandLineRunner`. All'avvio, simula l'interazione con il sistema creando diversi ordini per verificare che i calcoli e le stampe siano corretti.

---

## 🛠️ Tecniche Spring Utilizzate

### Dependency Injection & IoC
Abbiamo sfruttato `@Autowired` per iniettare automaticamente le liste di Bean nel `MenuService`. Spring scansiona il progetto e aggrega tutti i Bean di tipo `Pizza` e `Drink` in collezioni pronte all'uso.

### Esternalizzazione della Configurazione
I costi di servizio sono letti dinamicamente dal file `application.properties`:
```properties
pizzeria.costo-coperto=2.0
pizzeria.costo-consegna=1.5