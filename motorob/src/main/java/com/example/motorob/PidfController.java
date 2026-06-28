package com.example.motorob;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

public class PidfController {
    @FXML
    private TextField campPozitieDorita;

    @FXML
    private TextField campP;

    @FXML
    private TextField campI;

    @FXML
    private TextField campD;

    @FXML
    private TextField campF;

    @FXML
    private Label rezultatPutere;

    @FXML
    private Label rezultatPozitie;

    @FXML
    private Circle motor;

    private final PidfCalculator calculator = new PidfCalculator();
    private Timeline simulare;
    private double pozitieCurenta = 0;
    @FXML
    private void simuleaza() {
        try {
            double pozitieDorita = Double.parseDouble(campPozitieDorita.getText());
            double coeficientP = Double.parseDouble(campP.getText());
            double coeficientI = Double.parseDouble(campI.getText());
            double coeficientD = Double.parseDouble(campD.getText());
            double coeficientF = Double.parseDouble(campF.getText());
            if (simulare != null) {
                simulare.stop();
            }
            calculator.reseteaza();
            pozitieCurenta = 0;
            motor.setLayoutX(30); //muta cercul la inceputul barii
            simulare = new Timeline(
                    new KeyFrame(Duration.millis(20), event -> {
                        double putere = calculator.calculeaza(pozitieDorita, pozitieCurenta, coeficientP, coeficientI, coeficientD, coeficientF);
                        pozitieCurenta += putere * 0.05; //actualizeaza pozitia motorului
                        if (pozitieCurenta < 0) {
                            pozitieCurenta = 0;
                        } //ca sa nu permita pozitii negative
                        motor.setLayoutX(30 + pozitieCurenta * 0.5); //muta cercul pe bara
                        rezultatPutere.setText(
                                String.format("Output PIDF: %.2f", putere)
                        );
                        rezultatPozitie.setText(
                                String.format("Poziție: %.2f", pozitieCurenta)
                        );
                        if (Math.abs(pozitieDorita - pozitieCurenta) < 1) {
                            simulare.stop();
                        } //opreste simularea cand motorul ajunge unde trebuie
                    })
            );
            simulare.setCycleCount(Timeline.INDEFINITE); //repeta pana la oprire
            simulare.play();
        } catch (NumberFormatException e) {
            rezultatPutere.setText("Introdu date corecte");
            rezultatPozitie.setText("");
        } //cazul in care se introduc date gresite.
    }
}
