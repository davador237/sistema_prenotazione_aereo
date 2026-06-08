package org.example.sistema_prenotazione;

public class Flight {

    private final String compagnia;
    private final String numeroVolo;
    private final String partenza;
    private final String arrivo;
    private final String oraPartenza;
    private final String oraArrivo;
    private final String durata;
    private final double prezzo;
    private final String aeroportoPartenza;
    private final String aeroportoArrivo;
    private final boolean eco;

    public Flight(String compagnia,
                  String numeroVolo,
                  String partenza,
                  String arrivo,
                  String oraPartenza,
                  String oraArrivo,
                  String durata,
                  double prezzo,
                  String aeroportoPartenza,
                  String aeroportoArrivo,
                  boolean eco) {

        this.compagnia = compagnia;
        this.numeroVolo = numeroVolo;
        this.partenza = partenza;
        this.arrivo = arrivo;
        this.oraPartenza = oraPartenza;
        this.oraArrivo = oraArrivo;
        this.durata = durata;
        this.prezzo = prezzo;
        this.aeroportoPartenza = aeroportoPartenza;
        this.aeroportoArrivo = aeroportoArrivo;
        this.eco = eco;
    }

    public String getCompagnia() {
        return compagnia;
    }

    public String getNumeroVolo() {
        return numeroVolo;
    }

    public String getPartenza() {
        return partenza;
    }

    public String getArrivo() {
        return arrivo;
    }

    public String getOraPartenza() {
        return oraPartenza;
    }

    public String getOraArrivo() {
        return oraArrivo;
    }

    public String getDurata() {
        return durata;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public String getAeroportoPartenza() {
        return aeroportoPartenza;
    }

    public String getAeroportoArrivo() {
        return aeroportoArrivo;
    }

    public boolean isEco() {
        return eco;
    }

    public String getTratta() {
        return partenza + " → " + arrivo;
    }

    public String getPrezzoFormattato() {
        return String.format("%.2f €", prezzo).replace('.', ',');
    }
}