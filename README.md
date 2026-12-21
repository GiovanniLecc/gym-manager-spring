# Gym Manager in Spring Tools

La cartella che contiene questo README è il progetto Maven da importare. Spring Boot serve l'interfaccia Angular e le API dallo stesso indirizzo. I dati sono in MySQL o MariaDB di XAMPP.

## Avvio

1. Nel pannello XAMPP avvia **MySQL**. Per usare phpMyAdmin avvia anche Apache.
2. In phpMyAdmin crea il database `gym_manager`, oppure dalla scheda SQL esegui `create database if not exists gym_manager;`. Hibernate crea le due tabelle al primo avvio. In alternativa, su un database nuovo puoi eseguire `database/schema.sql`, lo schema del progetto originale.
3. In Spring Tools scegli **File → Import → Maven → Existing Maven Projects** e seleziona la cartella **GymManagerSpring** estratta dallo ZIP. Attendi che Maven carichi le dipendenze.
4. In `src/main/resources/application.properties` la connessione usa MySQL su `localhost:3307`, database `gym_manager`, utente `root` e password vuota come negli esercizi. Se il pannello XAMPP mostra la porta **3306**, cambia `${DB_PORT:3307}` in `${DB_PORT:3306}`. Se l'utente ha una password, aggiungi la variabile `DB_PASSWORD` in **Run Configurations → Environment**.
5. Avvia `com.example.gym.Application` con **Run As → Spring Boot App**. Apri **http://localhost:8081/**. Il frontend è già compilato. Per avviarlo non serve lanciare Angular separatamente.

## Struttura

- `gym-app/` contiene i sorgenti Angular e Bootstrap originali.
- `src/main/resources/static/` contiene il frontend compilato per Spring Boot. Gli URL verso Render sono sostituiti nel JavaScript generato con `/api/clienti` e `/api/corsi`. Il prefisso permette di aprire anche le pagine Angular `/clienti` e `/corsi` direttamente dal browser.
- `model`, `repository`, `service` e `controller` seguono la struttura del progetto didattico MVC. I controller restituiscono JSON per essere utilizzati da Angular.
- `clienti.corso_id` collega ciascun cliente al suo corso. Registrazione, trasferimento ed eliminazione del cliente aggiornano i posti del corso nella stessa transazione.

Il database iniziale è vuoto. Dalla pagina **Corsi** crea un corso con posti disponibili, poi dalla pagina **Clienti** aggiungi un iscritto e controlla che i posti diminuiscano di uno. Elimina l'iscritto per verificare che il posto venga restituito.

## Ricompilare il frontend dopo una modifica

Dalla cartella `gym-app` esegui `npm install` e `npm run build`. Dalla radice del progetto esegui `node scripts/integra-frontend.mjs`, poi riavvia Spring Boot. `npm install` può aggiornare il lockfile durante questo passaggio.
