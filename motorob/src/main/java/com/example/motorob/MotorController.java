package com.example.motorob;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MotorController {

    @FXML
    private TextField campTensiune;

    @FXML
    private TextField campCurent;

    @FXML
    private TextField campEficienta;

    @FXML
    private Label rezultatElectric;

    @FXML
    private Label rezultatMecanic;

    @FXML
    private void calculeaza() {

        try { //daca val sunt corecte
            double tensiune=Double.parseDouble(campTensiune.getText());
            double curent=Double.parseDouble(campCurent.getText());
            double eficienta=Double.parseDouble(campEficienta.getText());
            double putereElectrica=MotorCalculator.calculeazaPutereElectrica(tensiune, curent);
            double putereMecanica=MotorCalculator.calculeazaPutereMecanica(tensiune, curent, eficienta);

            rezultatElectric.setText("Putere electrica: "+String.format("%.2f", putereElectrica)+" W");
            rezultatMecanic.setText("Putere mecanica: "+String.format("%.2f", putereMecanica)+" W");

        } catch (NumberFormatException e) { //daca val sunt incorecte

            rezultatElectric.setText("Introdu valori corecte!");
            rezultatMecanic.setText(""); //sterge textul care o aparut mai inainte
        }
    }
}
