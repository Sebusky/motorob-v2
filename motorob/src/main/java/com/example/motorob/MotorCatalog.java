package com.example.motorob;

public class MotorCatalog {

    private String nume;
    private String tip;
    private String utilizare;
    private double tensiune;
    private double rpm;
    private double cuplu;

    public MotorCatalog(String nume, String tip, double tensiune, double rpm, double cuplu, String utilizare) {
        this.nume = nume;
        this.tip = tip;
        this.tensiune = tensiune;
        this.rpm = rpm;
        this.cuplu = cuplu;
        this.utilizare = utilizare;
    }
    public String getNume() {
        return nume;
    }
    public String getTip() {
        return tip;
    }
    public double getTensiune() {
        return tensiune;
    }
    public double getRpm() {
        return rpm;
    }
    public double getCuplu() {
        return cuplu;
    }
    public String getUtilizare() {
        return utilizare;
    }

    @Override
    public String toString() {
        return nume;
    }
}
