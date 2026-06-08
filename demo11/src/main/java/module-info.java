module org.example.sistema_prenotazione {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.example.sistema_prenotazione to javafx.fxml;
    exports org.example.sistema_prenotazione;
}