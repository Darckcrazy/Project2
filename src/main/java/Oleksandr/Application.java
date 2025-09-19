package Oleksandr;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Application {

    public static void main(String[] args) {
        Locale.setDefault(Locale.ITALY);
        Scanner sc = new Scanner(System.in);
        CollezioneGiochi catalogo = new CollezioneGiochi();

        boolean running = true;
        while (running) {

            System.out.println("=== Catalogo Giochi ===");
            System.out.println("1) Aggiungi Videogioco");
            System.out.println("2) Aggiungi Gioco da Tavolo");
            System.out.println("3) Ricerca per ID");
            System.out.println("4) Ricerca per prezzo inferiore a X");
            System.out.println("5) Ricerca giochi da tavolo per numero di giocatori");
            System.out.println("6) Rimuovi per ID");
            System.out.println("7) Aggiorna elemento esistente");
            System.out.println("8) Statistiche");
            System.out.println("9) Lista completa");
            System.out.println("10) Carica dati di esempio");
            System.out.println("0) Esci");

            int sel;
            try {
                sel = leggiInt(sc, "Scelta: ");
            } catch (RuntimeException e) {
                System.out.println("Errore: " + e.getMessage());
                System.out.println();
                continue;
            }

            try {
                switch (sel) {
                    case 1: {
                        int id = leggiInt(sc, "ID: ");
                        String titolo = leggiString(sc, "Titolo: ");
                        int anno = leggiInt(sc, "Anno: ");
                        double prezzo = leggiPosDouble(sc, "Prezzo: ");
                        String piattaforma = leggiString(sc, "Piattaforma: ");
                        double ore = leggiPosDouble(sc, "Durata (ore): ");
                        System.out.println("Genere " + Genere.listaGeneri());
                        Genere gen = Genere.from(leggiString(sc, "Genere: "));
                        catalogo.aggiungi(new Videogioco(id, titolo, anno, prezzo, piattaforma, ore, gen));
                        System.out.println("Videogioco aggiunto.");
                        break;
                    }
                    case 2: {
                        int id = leggiInt(sc, "ID: ");
                        String titolo = leggiString(sc, "Titolo: ");
                        int anno = leggiInt(sc, "Anno: ");
                        double prezzo = leggiPosDouble(sc, "Prezzo: ");
                        int giocatori = leggiInt(sc, "Numero giocatori (2..10): ");
                        int durata = leggiInt(sc, "Durata media (min): ");
                        catalogo.aggiungi(new GiocoDaTavolo(id, titolo, anno, prezzo, giocatori, durata));
                        System.out.println("Gioco da tavolo aggiunto.");
                        break;
                    }
                    case 3: {
                        int id = leggiInt(sc, "ID: ");
                        System.out.println(catalogo.getById(id));
                        break;
                    }
                    case 4: {
                        double max = leggiPosDouble(sc, "Prezzo massimo: ");
                        List<Giochi> ris = catalogo.cercaPerPrezzoInferioreA(max);
                        if (ris.isEmpty()) {
                            System.out.println("Nessun risultato.");
                        } else {
                            for (int i = 0; i < ris.size(); i++) {
                                System.out.println(ris.get(i));
                            }
                        }
                        break;
                    }
                    case 5: {
                        int n = leggiInt(sc, "Numero giocatori: ");
                        List<GiocoDaTavolo> ris = catalogo.cercaGiocoTavoloPerNumeroGiocatori(n);
                        if (ris.isEmpty()) {
                            System.out.println("Nessun risultato.");
                        } else {
                            for (int i = 0; i < ris.size(); i++) {
                                System.out.println(ris.get(i));
                            }
                        }
                        break;
                    }
                    case 6: {
                        int id = leggiInt(sc, "ID da rimuovere: ");
                        catalogo.rimuovi(id);
                        System.out.println("Rimosso.");
                        break;
                    }
                    case 7: {
                        int id = leggiInt(sc, "ID da aggiornare: ");
                        System.out.println("Tipo 1) Videogioco  2) Gioco da tavolo");
                        String t = sc.nextLine().trim();
                        if ("1".equals(t)) {
                            String titolo = leggiString(sc, "Titolo: ");
                            int anno = leggiInt(sc, "Anno: ");
                            double prezzo = leggiPosDouble(sc, "Prezzo: ");
                            String piattaforma = leggiString(sc, "Piattaforma: ");
                            double ore = leggiPosDouble(sc, "Durata (ore): ");
                            System.out.println("Genere " + Genere.listaGeneri());
                            Genere gen = Genere.from(leggiString(sc, "Genere: "));
                            catalogo.aggiorna(id, new Videogioco(id, titolo, anno, prezzo, piattaforma, ore, gen));
                        } else if ("2".equals(t)) {
                            String titolo = leggiString(sc, "Titolo: ");
                            int anno = leggiInt(sc, "Anno: ");
                            double prezzo = leggiPosDouble(sc, "Prezzo: ");
                            int giocatori = leggiInt(sc, "Numero giocatori: ");
                            int durata = leggiInt(sc, "Durata media (min): ");
                            catalogo.aggiorna(id, new GiocoDaTavolo(id, titolo, anno, prezzo, giocatori, durata));
                        } else {
                            System.out.println("Tipo non valido.");
                        }
                        break;
                    }
                    case 8: {
                        System.out.println(catalogo.statistiche());
                        break;
                    }
                    case 9: {
                        List<Giochi> tutti = catalogo.getTutti();
                        if (tutti.isEmpty()) {
                            System.out.println("Catalogo vuoto.");
                        } else {
                            for (int i = 0; i < tutti.size(); i++) {
                                System.out.println(tutti.get(i));
                            }
                        }
                        break;
                    }
                    case 10: {
                        caricaEsempi(catalogo);
                        System.out.println("Dati di esempio caricati.");
                        break;
                    }
                    case 0: {
                        running = false;
                        break;
                    }
                    default: {
                        System.out.println("Scelta non valida.");
                        break;
                    }
                }
            } catch (RuntimeException e) {
                System.out.println("Errore: " + e.getMessage());
            }
            System.out.println();
        }
        sc.close();
        System.out.println("Arrivederci!");
    }

    private static String leggiString(Scanner sc, String s) {
        System.out.print(s);
        String line = sc.nextLine();
        line = line.trim();
        if (line.length() == 0) {
            throw new IllegalArgumentException("Valore obbligatorio.");
        }
        return line;
    }

    private static int leggiInt(Scanner sc, String s) {
        System.out.print(s);
        String txt = sc.nextLine();
        try {
            return Integer.parseInt(txt.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Numero intero non valido.");
        }
    }


    private static double leggiPosDouble(Scanner sc, String p) {
        System.out.print(p);
        try {
            String raw = sc.nextLine();
            raw = raw.trim().replace(',', '.');
            double v = Double.parseDouble(raw);
            if (v <= 0) {
                throw new IllegalArgumentException("Valore deve essere positivo.");
            }
            return v;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Numero non valido.");
        }
    }

    // Inserisce alcuni elementi di prova
    private static void caricaEsempi(CollezioneGiochi c) {
        c.aggiungi(new Videogioco(1, "Elden Ring", 2022, 59.99, "PC", 80, Genere.RPG));
        c.aggiungi(new Videogioco(2, "Gran Turismo 7", 2022, 49.99, "PS5", 40, Genere.CORSE));
        c.aggiungi(new GiocoDaTavolo(3, "Catan", 1995, 34.90, 4, 75));
        c.aggiungi(new GiocoDaTavolo(4, "Carcassonne", 2000, 29.90, 5, 45));
        c.aggiungi(new Videogioco(5, "FIFA", 2024, 69.99, "XBOX", 20, Genere.SPORT));
    }
}
