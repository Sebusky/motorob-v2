module com.example.motorob {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.motorob to javafx.fxml;
    exports com.example.motorob;
}