package org.example.sistema_prenotazione;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class Main {

    @FXML private VBox homePane;
    @FXML private VBox searchPane;
    @FXML private VBox resultsPane;
    @FXML private VBox servicePane;
    @FXML private VBox passengerPane;
    @FXML private VBox confirmationPane;

    @FXML private ComboBox<String> cmbHomePartenza;
    @FXML private ComboBox<String> cmbHomeArrivo;
    @FXML private ComboBox<String> cmbPartenza;
    @FXML private ComboBox<String> cmbArrivo;

    @FXML private DatePicker dataAndata;
    @FXML private TextField txtOra;
    @FXML private Spinner<Integer> spinnerPasseggeri;

    @FXML private Label lblHeaderResults;
    @FXML private Label lblSubHeaderResults;
    @FXML private ListView<Flight> listVoli;

    @FXML private Label lblServizioNumero;
    @FXML private Label lblServizioTratta;
    @FXML private Label lblServizioInfo;
    @FXML private Label lblPrezzoServizio;
    @FXML private Label lblTotaleBar;
    @FXML private Label lblTotalePasseggero;

    @FXML private RadioButton radioEconomy;
    @FXML private RadioButton radioBusiness;
    @FXML private RadioButton radioFirst;
    @FXML private ToggleGroup gruppoClasse;

    @FXML private TextField txtNome;
    @FXML private TextField txtCognome;
    @FXML private DatePicker dataNascita;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtEmail;

    @FXML private Label lblConfermaNome;
    @FXML private Label lblConfermaEmail;
    @FXML private Label lblConfermaVolo;
    @FXML private Label lblConfermaPrezzo;
    @FXML private Label lblConfermaCodice;
    @FXML private Label lblConfermaMessaggio;

    private final ObservableList<Flight> tuttiIVoli = FXCollections.observableArrayList();
    private final ObservableList<Flight> risultati = FXCollections.observableArrayList();
    private final SecureRandom random = new SecureRandom();

    private Flight voloSelezionato;

    @FXML
    public void initialize() {
        Locale.setDefault(Locale.ITALY);

        caricaAeroporti();
        caricaVoliDemo();
        configuraListaVoli();

        mostraSolo(homePane);
    }

    private void caricaAeroporti() {
        List<String> aeroporti = List.of(
                "Parigi Charles de Gaulle",
                "Milano Malpensa",
                "Roma Fiumicino",
                "Londra Heathrow",
                "Madrid Barajas",
                "New York JFK",
                "Dubai International",
                "Tokyo Haneda",
                "Berlino Brandenburg",
                "Amsterdam Schiphol"
        );

        cmbHomePartenza.setItems(FXCollections.observableArrayList(aeroporti));
        cmbHomeArrivo.setItems(FXCollections.observableArrayList(aeroporti));
        cmbPartenza.setItems(FXCollections.observableArrayList(aeroporti));
        cmbArrivo.setItems(FXCollections.observableArrayList(aeroporti));

        cmbHomePartenza.setValue("Parigi Charles de Gaulle");
        cmbHomeArrivo.setValue("Milano Malpensa");

        cmbPartenza.setValue("Parigi Charles de Gaulle");
        cmbArrivo.setValue("Milano Malpensa");

        dataAndata.setValue(LocalDate.now().plusDays(7));
        txtOra.setText("16:00");

        spinnerPasseggeri.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 6, 1)
        );

        radioEconomy.setSelected(true);
    }

    private void caricaVoliDemo() {
        tuttiIVoli.addAll(
                new Flight("AEROITALIA", "AZ 3920", "Parigi", "Milano", "16:35", "18:05", "1h 30min", 79.90, "Charles de Gaulle", "Malpensa", true),
                new Flight("AEROITALIA", "AZ 1741", "Parigi", "Milano", "17:15", "18:45", "1h 30min", 89.90, "Charles de Gaulle", "Malpensa", false),
                new Flight("SKY EUROPE", "SE 8122", "Parigi", "Milano", "18:00", "19:30", "1h 30min", 99.90, "Charles de Gaulle", "Malpensa", true),
                new Flight("AIR FRANCE", "AF 8824", "Parigi", "Milano", "19:10", "20:35", "1h 25min", 129.90, "Charles de Gaulle", "Malpensa", true),

                new Flight("AEROITALIA", "AZ 2110", "Milano", "Parigi", "09:30", "11:00", "1h 30min", 84.90, "Malpensa", "Charles de Gaulle", false),
                new Flight("AIR FRANCE", "AF 7432", "Milano", "Parigi", "14:25", "15:55", "1h 30min", 119.90, "Malpensa", "Charles de Gaulle", true),

                new Flight("AEROITALIA", "AZ 5100", "Roma", "Londra", "08:40", "10:20", "2h 40min", 149.90, "Fiumicino", "Heathrow", true),
                new Flight("SKY EUROPE", "SE 6601", "Londra", "Roma", "12:15", "15:50", "2h 35min", 159.90, "Heathrow", "Fiumicino", false),

                new Flight("AEROITALIA", "AZ 7780", "Madrid", "Parigi", "10:00", "12:05", "2h 05min", 109.90, "Barajas", "Charles de Gaulle", true),
                new Flight("AIR FRANCE", "AF 4510", "Parigi", "New York", "11:30", "14:05", "8h 35min", 599.90, "Charles de Gaulle", "JFK", true),
                new Flight("EMIRATES", "EK 702", "Dubai", "Tokyo", "02:25", "17:10", "9h 45min", 719.90, "Dubai International", "Haneda", true),
                new Flight("KLM", "KL 808", "Amsterdam", "Berlino", "19:00", "20:20", "1h 20min", 109.90, "Schiphol", "Brandenburg", false)
        );
    }

    private void configuraListaVoli() {
        listVoli.setItems(risultati);

        listVoli.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Flight volo, boolean empty) {
                super.updateItem(volo, empty);

                if (empty || volo == null) {
                    setText(null);
                    setGraphic(null);
                    setOnMouseClicked(null);
                    return;
                }

                setText(null);
                setGraphic(creaCardVolo(volo));

                setOnMouseClicked(event -> {
                    if (!isEmpty()) {
                        selezionaVolo(volo);
                    }
                });
            }
        });
    }

    private VBox creaCardVolo(Flight volo) {
        Label logo = new Label("✈  " + volo.getCompagnia() + "  " + volo.getNumeroVolo());
        logo.getStyleClass().add(
                volo.getCompagnia().equals("AIR FRANCE") ? "logo-red" : "logo-green"
        );

        Label prezzo = new Label("da " + volo.getPrezzoFormattato());
        prezzo.getStyleClass().add("price-red");

        Region spazio = new Region();
        HBox.setHgrow(spazio, Priority.ALWAYS);

        HBox top = new HBox(8, logo, spazio, prezzo);
        top.setAlignment(Pos.CENTER_LEFT);

        Label oraPartenza = new Label(volo.getOraPartenza());
        oraPartenza.getStyleClass().add("time-big");

        Label durata = new Label("────────  " + volo.getDurata() + "  ────────");
        durata.getStyleClass().add("duration");

        Label oraArrivo = new Label(volo.getOraArrivo());
        oraArrivo.getStyleClass().add("time-big");

        HBox orari = new HBox(8, oraPartenza, durata, oraArrivo);
        orari.setAlignment(Pos.CENTER);

        Label partenza = new Label(volo.getPartenza());
        partenza.getStyleClass().add("station");

        Label arrivo = new Label(volo.getArrivo());
        arrivo.getStyleClass().add("station");

        Region spazioStazioni = new Region();
        HBox.setHgrow(spazioStazioni, Priority.ALWAYS);

        HBox stazioni = new HBox(10, partenza, spazioStazioni, arrivo);

        Label aeroporti = new Label(volo.getAeroportoPartenza() + "  →  " + volo.getAeroportoArrivo());
        aeroporti.getStyleClass().add("airport-small");

        Label dettagli = new Label("Dettagli  ⓘ" + (volo.isEco() ? "   CO₂ ridotta" : ""));
        dettagli.getStyleClass().add("details-label");

        VBox box = new VBox(10, top, new Separator(), orari, stazioni, aeroporti, new Separator(), dettagli);
        box.getStyleClass().add("flight-card");

        box.setOnMouseClicked(event -> selezionaVolo(volo));

        return box;
    }

    @FXML
    private void apriRicercaCompleta() {
        cmbPartenza.setValue(cmbHomePartenza.getValue());
        cmbArrivo.setValue(cmbHomeArrivo.getValue());
        mostraSolo(searchPane);
    }

    @FXML
    private void scambiaHome() {
        String temp = cmbHomePartenza.getValue();
        cmbHomePartenza.setValue(cmbHomeArrivo.getValue());
        cmbHomeArrivo.setValue(temp);
    }

    @FXML
    private void scambiaRicerca() {
        String temp = cmbPartenza.getValue();
        cmbPartenza.setValue(cmbArrivo.getValue());
        cmbArrivo.setValue(temp);
    }

    @FXML
    private void cercaVoli() {
        String partenzaCompleta = cmbPartenza.getValue();
        String arrivoCompleto = cmbArrivo.getValue();

        if (partenzaCompleta == null || arrivoCompleto == null || partenzaCompleta.equals(arrivoCompleto)) {
            mostraErrore("Inserisci due aeroporti diversi.");
            return;
        }

        if (dataAndata.getValue() == null || dataAndata.getValue().isBefore(LocalDate.now())) {
            mostraErrore("La data deve essere oggi o futura.");
            return;
        }

        String cittaPartenza = estraiCitta(partenzaCompleta);
        String cittaArrivo = estraiCitta(arrivoCompleto);

        List<Flight> filtrati = tuttiIVoli.stream()
                .filter(v -> v.getPartenza().equals(cittaPartenza) && v.getArrivo().equals(cittaArrivo))
                .collect(Collectors.toList());

        if (filtrati.isEmpty()) {
            filtrati = tuttiIVoli.stream()
                    .filter(v -> v.getPartenza().equals(cittaPartenza) || v.getArrivo().equals(cittaArrivo))
                    .collect(Collectors.toList());
        }

        risultati.setAll(filtrati);

        lblHeaderResults.setText(cittaPartenza + " → " + cittaArrivo);
        lblSubHeaderResults.setText(
                formattaData(dataAndata.getValue()) +
                        " " + txtOra.getText() +
                        " • " + spinnerPasseggeri.getValue() +
                        " Adulto"
        );

        mostraSolo(resultsPane);
    }

    private String estraiCitta(String aeroporto) {
        if (aeroporto.startsWith("Parigi")) return "Parigi";
        if (aeroporto.startsWith("Milano")) return "Milano";
        if (aeroporto.startsWith("Roma")) return "Roma";
        if (aeroporto.startsWith("Londra")) return "Londra";
        if (aeroporto.startsWith("Madrid")) return "Madrid";
        if (aeroporto.startsWith("New York")) return "New York";
        if (aeroporto.startsWith("Dubai")) return "Dubai";
        if (aeroporto.startsWith("Tokyo")) return "Tokyo";
        if (aeroporto.startsWith("Berlino")) return "Berlino";
        if (aeroporto.startsWith("Amsterdam")) return "Amsterdam";
        return aeroporto;
    }

    private void selezionaVolo(Flight volo) {
        voloSelezionato = volo;

        lblServizioNumero.setText(volo.getCompagnia() + "  " + volo.getNumeroVolo());
        lblServizioTratta.setText(volo.getTratta());
        lblServizioInfo.setText(
                spinnerPasseggeri.getValue() +
                        " Adulto • " +
                        formattaData(dataAndata.getValue()) +
                        " • " +
                        volo.getOraPartenza() +
                        " - " +
                        volo.getOraArrivo()
        );

        aggiornaPrezzi();
        mostraSolo(servicePane);
    }

    @FXML
    private void aggiornaPrezzi() {
        if (voloSelezionato == null) {
            return;
        }

        String totale = formattaEuro(calcolaTotale());

        lblPrezzoServizio.setText(totale);
        lblTotaleBar.setText(totale);
        lblTotalePasseggero.setText(totale);
    }

    @FXML
    private void continuaDatiPasseggero() {
        if (voloSelezionato == null) {
            mostraErrore("Seleziona prima un volo.");
            return;
        }

        lblTotalePasseggero.setText(formattaEuro(calcolaTotale()));
        mostraSolo(passengerPane);
    }

    @FXML
    private void confermaPrenotazione() {
        if (voloSelezionato == null) {
            mostraErrore("Seleziona prima un volo.");
            return;
        }

        if (txtNome.getText().trim().isEmpty() || txtCognome.getText().trim().isEmpty()) {
            mostraErrore("Nome e cognome sono obbligatori.");
            return;
        }

        if (!txtEmail.getText().trim().matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) {
            mostraErrore("Inserisci un indirizzo email valido.");
            return;
        }

        if (txtTelefono.getText().trim().length() < 6) {
            mostraErrore("Inserisci un numero di telefono valido.");
            return;
        }

        String nomeCompleto = txtNome.getText().trim() + " " + txtCognome.getText().trim();
        String email = txtEmail.getText().trim();
        String codice = "AV-" + (100000 + random.nextInt(900000));

        lblConfermaNome.setText(nomeCompleto);
        lblConfermaEmail.setText(email);

        lblConfermaVolo.setText(
                voloSelezionato.getCompagnia() + " " +
                        voloSelezionato.getNumeroVolo() + " - " +
                        voloSelezionato.getTratta()
        );

        lblConfermaPrezzo.setText(formattaEuro(calcolaTotale()));
        lblConfermaCodice.setText(codice);

        lblConfermaMessaggio.setText(
                "È STATA MANDATA ALL'INDIRIZZO "
                        + email.toUpperCase()
                        + " LA PROCEDURA PER EFFETTUARE IL PAGAMENTO. GRAZIE E ARRIVEDERCI."
        );

        mostraSolo(confirmationPane);
    }

    @FXML
    private void nuovaPrenotazione() {
        resetCampiPasseggero();
        voloSelezionato = null;

        cmbHomePartenza.setValue("Parigi Charles de Gaulle");
        cmbHomeArrivo.setValue("Milano Malpensa");
        cmbPartenza.setValue("Parigi Charles de Gaulle");
        cmbArrivo.setValue("Milano Malpensa");

        dataAndata.setValue(LocalDate.now().plusDays(7));
        txtOra.setText("16:00");
        spinnerPasseggeri.getValueFactory().setValue(1);
        radioEconomy.setSelected(true);

        risultati.clear();

        mostraSolo(homePane);
    }

    @FXML
    private void tornaHome() {
        mostraSolo(homePane);
    }

    @FXML
    private void tornaRicerca() {
        mostraSolo(searchPane);
    }

    @FXML
    private void tornaRisultati() {
        mostraSolo(resultsPane);
    }

    @FXML
    private void tornaServizio() {
        mostraSolo(servicePane);
    }

    private double calcolaTotale() {
        if (voloSelezionato == null) {
            return 0.0;
        }

        double moltiplicatore;

        if (radioBusiness.isSelected()) {
            moltiplicatore = 1.75;
        } else if (radioFirst.isSelected()) {
            moltiplicatore = 2.60;
        } else {
            moltiplicatore = 1.00;
        }

        return voloSelezionato.getPrezzo() * spinnerPasseggeri.getValue() * moltiplicatore;
    }

    private String formattaEuro(double valore) {
        return String.format("%.2f €", valore).replace('.', ',');
    }

    private String formattaData(LocalDate data) {
        return data.format(DateTimeFormatter.ofPattern("d MMM yyyy", Locale.ITALIAN));
    }

    private void mostraSolo(VBox pane) {
        homePane.setVisible(false);
        homePane.setManaged(false);

        searchPane.setVisible(false);
        searchPane.setManaged(false);

        resultsPane.setVisible(false);
        resultsPane.setManaged(false);

        servicePane.setVisible(false);
        servicePane.setManaged(false);

        passengerPane.setVisible(false);
        passengerPane.setManaged(false);

        confirmationPane.setVisible(false);
        confirmationPane.setManaged(false);

        pane.setVisible(true);
        pane.setManaged(true);
    }

    private void mostraErrore(String messaggio) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Attenzione");
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }

    private void resetCampiPasseggero() {
        txtNome.clear();
        txtCognome.clear();
        dataNascita.setValue(null);
        txtTelefono.clear();
        txtEmail.clear();

        lblConfermaNome.setText("-");
        lblConfermaEmail.setText("-");
        lblConfermaVolo.setText("-");
        lblConfermaPrezzo.setText("-");
        lblConfermaCodice.setText("-");
        lblConfermaMessaggio.setText("");
    }
}