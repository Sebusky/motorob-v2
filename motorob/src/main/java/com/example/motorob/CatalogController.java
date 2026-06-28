package com.example.motorob;

import javafx.animation.RotateTransition;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import javafx.scene.image.Image;

public class CatalogController {
    @FXML
    private ListView<MotorCatalog> listaMotoare;

    @FXML
    private Label numeLabel;

    @FXML
    private Label tensiuneLabel;

    @FXML
    private Label rpmLabel;

    @FXML
    private Label cupluLabel;

    @FXML
    private Label tipLabel;

    @FXML
    private Label putereLabel;

    @FXML
    private Label utilizareLabel;

    @FXML
    private ImageView roataImage;

    private RotateTransition animatie;

    @FXML
    public void initialize() {
        roataImage.setImage(
                new Image(
                        getClass().getResourceAsStream("bevel-gear.png")
                )
        );

        listaMotoare.setItems(
                FXCollections.observableArrayList(
                        new MotorCatalog("Yellow Jacket 435", "Motor", 12, 435, 3.3, "Drivetrain"),
                        new MotorCatalog("Yellow Jacket 312", "Motor", 12, 312, 4.6, "Ridicare"),
                        new MotorCatalog("REV HD Hex", "Motor", 12, 6000, 0.24, "Intake"),
                        new MotorCatalog("REV Core Hex", "Motor", 12, 125, 3.2, "Mecanism lent"),
                        new MotorCatalog("REV Smart Servo", "Servo", 6, 60, 1.8, "Claw"),
                        new MotorCatalog("goBILDA Torque Servo", "Servo", 6, 45, 2.9, "Braț articulat"),
                        new MotorCatalog("goBILDA Speed Servo", "Servo", 6, 90, 1.4, "Acțiune rapidă")
                        //aici am luat de pe site'ul de la gobilda, cat si de pe rev rob si rev crossover products si stiind deja ce vreau sa fac, am folosit chat gpt pt a lua datele exacte(tensiune, rpm, cuplu si utilizare), cat si un clasament cu care s-ar misca mai repede sau mai greu pentru animatia de rotire pe care am facut'o.
                )
        );

        listaMotoare.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, oldMotor, motor) -> {
                    if (motor != null) {
                        afiseazaMotor(motor);
                    }
                }); //change cand dai click pe altcv
    }

    private void afiseazaMotor(MotorCatalog motor) {
        numeLabel.setText(motor.getNume());
        tensiuneLabel.setText(
                motor.getTensiune() + " V"
        );
        rpmLabel.setText(
                motor.getRpm() + " RPM"
        );
        cupluLabel.setText(
                motor.getCuplu() + " Nm"
        );
        tipLabel.setText(
                motor.getTip()
        );
        utilizareLabel.setText(
                motor.getUtilizare()
        );
        double vitezaUnghiulara = (2 * Math.PI * motor.getRpm()) / 60;
        double putere = motor.getCuplu() * vitezaUnghiulara;
        putereLabel.setText(
                String.format("%.2f W", putere)
        );
        pornesteAnimatia(motor);
    }

    private void pornesteAnimatia(MotorCatalog motor) {
        if (animatie != null) {
            animatie.stop();
        }
        double durata = Math.max(0.1, 1000.0 / motor.getRpm());
        animatie = new RotateTransition(Duration.seconds(durata), roataImage);
        animatie.setByAngle(360);
        animatie.setCycleCount(
                RotateTransition.INDEFINITE
        );
        animatie.play();
    }
}
