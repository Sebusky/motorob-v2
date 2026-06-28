package com.example.motorob;

public class MotorCalculator {

    public static double calculeazaPutereElectrica(double tensiune, double curent) {
        return tensiune*curent;
        // P=U*I(formula puterii electrice)
        // P=putere electrica (W)
        // U=tensiune (V)
        // I=curent (A)
        //(multumesc dna de fizica)
    }
    public static double calculeazaPutereMecanica(double tensiune, double curent, double eficienta) {
        double putereElectrica = calculeazaPutereElectrica(tensiune, curent);
        return putereElectrica*eficienta/100;
        // putere mecanica = putere electrica * eficienta / 100
        // eficienta este exprimata in procente (%)
    }
}
