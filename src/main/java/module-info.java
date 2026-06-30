module com.mycompany.cantina {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.cantina to javafx.fxml;
    exports com.mycompany.cantina;
}