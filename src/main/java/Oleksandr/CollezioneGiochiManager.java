package Oleksandr;

import java.util.*;
import java.util.stream.Collectors;
// Usa intenzionalmente Collections (Map, List), lambda e Stream API.
class CollezioneGiochi {

    // Mappa per ID -> gioco (O(1) per get/put/remove)
    private final Map<Integer, Giochi> byId = new HashMap<>();

    // Comparator “parlanti”
    private static final Comparator<Giochi> BY_PRICE_ASC = Comparator.comparingDouble(Giochi::getPrezzo);
    private static final Comparator<Giochi> BY_TITLE_CI  = Comparator.comparing(Giochi::getTitolo, String.CASE_INSENSITIVE_ORDER);

    // Aggiunta (no duplicati)
    public void aggiungi(Giochi gioco) {
        Objects.requireNonNull(gioco);
        if (byId.putIfAbsent(gioco.getId(), gioco) != null)
            throw new IllegalArgumentException("ID già presente: " + gioco.getId());
    }

    // Ricerca per ID
    public Giochi getById(int id) {
        return Optional.ofNullable(byId.get(id))
                .orElseThrow(() -> new NoSuchElementException("ID inesistente: " + id));
    }

    // Ricerca per prezzo: lista di giochi con prezzo < soglia, ordinati per prezzo (lambda + stream)
    public List<Giochi> cercaPerPrezzoInferioreA(double prezzo) {
        return byId.values().stream()
                .filter(g -> g.getPrezzo() < prezzo)
                .sorted(BY_PRICE_ASC)
                .toList();
    }

    // Ricerca per numero di giocatori (solo giochi da tavolo)
    public List<GiocoDaTavolo> cercaGiocoTavoloPerNumeroGiocatori(int n) {
        return byId.values().stream()
                .filter(GiocoDaTavolo.class::isInstance)
                .map(GiocoDaTavolo.class::cast)
                .filter(g -> g.getNumeroGiocatori() == n)
                .sorted(BY_TITLE_CI)
                .toList();
    }

    // Variante utile: “almeno N giocatori”
    public List<GiocoDaTavolo> cercaGiocoTavoloAlmenoGiocatori(int n) {
        return byId.values().stream()
                .filter(GiocoDaTavolo.class::isInstance)
                .map(GiocoDaTavolo.class::cast)
                .filter(g -> g.getNumeroGiocatori() >= n)
                .sorted(BY_TITLE_CI.thenComparingInt(GiocoDaTavolo::getNumeroGiocatori))
                .toList();
    }

    // Rimozione per ID
    public void rimuovi(int id) {
        if (byId.remove(id) == null) throw new NoSuchElementException("ID inesistente: " + id);
    }

    // Aggiornamento (sostituzione dell'oggetto con lo stesso ID)
    public void aggiorna(int id, Giochi nuovo) {
        if (nuovo == null || nuovo.getId() != id)
            throw new IllegalArgumentException("L'ID del nuovo oggetto deve coincidere.");
        if (!byId.containsKey(id)) throw new NoSuchElementException("ID inesistente: " + id);
        byId.put(id, nuovo);
    }

    // Statistiche della collezione con Stream (valute formattate secondo locale)
    public String statistiche() {
        var valori = byId.values();
        long tot = valori.size();
        long totVideogiochi = valori.stream().filter(Videogioco.class::isInstance).count();
        long totTavolo = valori.stream().filter(GiocoDaTavolo.class::isInstance).count();

        Optional<Giochi> maxPrezzo = valori.stream().max(BY_PRICE_ASC);
        Optional<Giochi> minPrezzo = valori.stream().min(BY_PRICE_ASC);

        double media = valori.stream().mapToDouble(Giochi::getPrezzo).average().orElse(0.0);

        Map<Integer, Long> perAnno = valori.stream()
                .collect(Collectors.groupingBy(Giochi::getAnnoPubblicazione, Collectors.counting()));

        Map<Integer, String> idToTitolo = valori.stream()
                .collect(Collectors.toMap(Giochi::getId, Giochi::getTitolo, (a, b) -> a, TreeMap::new));

        var currency = java.text.NumberFormat.getCurrencyInstance();

        String maxStr = maxPrezzo
                .map(g -> "%s (%s)".formatted(g.getTitolo(), currency.format(g.getPrezzo())))
                .orElse("N/D");
        String minStr = minPrezzo
                .map(g -> "%s (%s)".formatted(g.getTitolo(), currency.format(g.getPrezzo())))
                .orElse("N/D");

        return """
                Statistiche:
                - Totale elementi: %d
                - Videogiochi: %d
                - Giochi da tavolo: %d
                - Più economico: %s
                - Più costoso: %s
                - Prezzo medio: %s
                - Elementi per anno: %s
                - Mappa ID->Titolo: %s
                """.formatted(
                tot,
                totVideogiochi,
                totTavolo,
                minStr,
                maxStr,
                currency.format(media),
                perAnno,
                idToTitolo
        );
    }

    // Lista di tutti i giochi ordinati per titolo
    public List<Giochi> getTutti() {
        return byId.values().stream()
                .sorted(BY_TITLE_CI)
                .toList();
    }
}
