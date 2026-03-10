# 🍕 Pizzeria Spring Boot & JDBC System

Questa applicazione **Spring Boot** simula la gestione completa di una pizzeria, evolvendosi da un sistema in-memory a una soluzione enterprise con persistenza su database relazionale e generazione automatica di dati realistici.

---

## 🚀 Funzionalità Avanzate

* **Persistenza Relazionale:** Gestione dei dati tramite **Spring JDBC (JdbcTemplate)** per garantire velocità e controllo granulare sulle query SQL.
* **Menù Polimorfico su DB:** Archiviazione di Pizze e Drink in un'unica tabella `prodotti` con gestione dei tipi tramite discriminatori.
* **Seeding Intelligente:** Popolamento automatico del database all'avvio utilizzando **JavaFaker** per creare un'anagrafica clienti realistica.
* **Gestione Relazioni Many-to-Many:** Sistema di ordini complesso che collega clienti e prodotti tramite tabelle di join (`ordini_prodotti`).
* **Containerizzazione:** Database MySQL 8.0 pre-configurato tramite **Docker Compose** per un ambiente di sviluppo isolato e riproducibile.

---

## 🏗️ Architettura del Progetto

Il progetto implementa una **Layered Architecture** con focus sulla persistenza:



### 1. Data Access Layer (DAO)
* **`ProdottoDAO`**: Gestisce il CRUD dei prodotti, convertendo le liste di ingredienti (Java List) in stringhe SQL e viceversa tramite `RowMapper` personalizzati.
* **`ClienteDAO` & `OrdineDAO`**: Gestiscono l'anagrafica e la testata degli ordini, assicurando l'integrità dei dati tra le tabelle.

### 2. Service Layer
* **`MenuService`**: Coordina l'inizializzazione del database e il recupero dei prodotti.
* **`OrdineService`**: Applica la logica di business, calcolando i totali comprensivi di costi di servizio (coperto/consegna) letti da `application.properties`.

### 3. Model & Mapping
* **Polimorfismo**: Utilizzo di classi astratte e interfacce per gestire la diversità tra Pizze e Drink.
* **RowMappers**: Implementazioni custom di `RowMapper<T>` per mappare i set di risultati SQL in oggetti Java complessi.

## 🛠️ Tecniche Spring & Database Utilizzate

### Inizializzazione SQL Automatica
Il sistema utilizza i file `schema.sql` per definire la struttura delle tabelle (Clienti, Prodotti, Ordini) all'avvio, garantendo che l'ambiente sia sempre allineato al codice Java.

### Integrazione JavaFaker
Per simulare un carico di lavoro reale senza inserimento manuale, abbiamo integrato **JavaFaker** nel `PizzeriaRunner` per generare:
* Nomi e cognomi reali per i clienti.
* Numeri di telefono formattati.
* Associazioni casuali tra clienti e prodotti.

---

## 🚦 Setup e Avvio

### 1. Database (Docker)
Assicurati di avere Docker installato e avvia il database MySQL:
```bash
docker-compose up -d
```

### 2. Esecuzione dell'App
Avviare l'applicazione tramite il proprio IDE preferito (es. IntelliJ IDEA) o tramite comando Maven da terminale:
```bash
mvn spring-boot:run
```

## 🛠️ Tecniche Spring & Database Utilizzate

### Inizializzazione SQL Automatica
Il sistema sfrutta il file `schema.sql` (posizionato in `src/main/resources`) per definire e resettare la struttura delle tabelle ad ogni avvio. Questo garantisce che l'ambiente sia sempre coerente con il codice Java, eliminando la necessità di configurazioni manuali del DB e facilitando il deployment in ambienti containerizzati.

### Integrazione JavaFaker & Seeding
Per simulare un carico di lavoro reale, abbiamo integrato **JavaFaker** nel `PizzeriaRunner`. Questa tecnica permette di:
* **Generare anagrafiche realistiche**: Creazione di nomi, cognomi e numeri di telefono verosimili per i clienti.
* **Testare relazioni Many-to-Many**: Creare associazioni casuali tra clienti e prodotti per verificare la robustezza della tabella ponte `ordini_prodotti`.
* **Validazione logica**: Verificare la precisione del calcolo dei totali su un dataset dinamico che cambia ad ogni esecuzione.

### Mapping Avanzato con RowMapper
Sono stati implementati dei `RowMapper` personalizzati per gestire la logica di business durante l'estrazione dei dati:
* **Conversione Tipi**: Trasformazione della stringa CSV memorizzata nel DB in una `List<String>` Java per gli ingredienti.
* **Ricostruzione Polimorfica**: Logica di istanziazione differenziata tra oggetti `Pizza` e `Drink` basata sulla colonna discriminatore presente nel database.

---

## 📊 Esempio di Report Generato
All'avvio, l'applicazione esegue una simulazione completa e stampa in console un report dettagliato:

```text
=== STARTUP PIZZERIA ===
Generazione clienti di test...
Simulazione ordini in corso...

=== REPORT SERATA ===
ORDINE N. 1, Cliente: Ing. Augusto Negri
PRODOTTI ORDINATI: 
- Pizza: Marinara [pomodoro, aglio, origano] - € 5.00
- Drink: Prosecco (11.0%) - € 5.00
TIPOLOGIA ORDINE: AL_TAVOLO
TOTALE ORDINE (inclusi costi servizio): € 12.00