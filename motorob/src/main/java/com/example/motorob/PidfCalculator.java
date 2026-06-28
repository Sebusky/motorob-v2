package com.example.motorob;

public class PidfCalculator {

    private double sumaErorilor = 0;
    private double eroareAnterioara = 0;

    public double calculeaza(double pozitieDorita, double pozitieCurenta, double coeficientP, double coeficientI, double coeficientD, double coeficientF) {
        double eroare=pozitieDorita-pozitieCurenta; //eroarea reprezinta diferenta dintre pozitia dorita si pozitia curenta
        //I (Integral) => aduna toate erorile din trecut
        //folosit pentru a elimina eroarea ramasa atunci cand motorul nu ajunge exact la pozitia dorita
        sumaErorilor+=eroare;
        double derivata=eroare-eroareAnterioara;
        //D (Derivative) masoara cat de repede se modifica eroarea
        //ajuta la reducerea oscilatiilor si a depasirii tintei
        eroareAnterioara=eroare; //salveaza eroarea pt urmatorul calcul
        return coeficientP*eroare+coeficientI*sumaErorilor+coeficientD*derivata+coeficientF*pozitieDorita; //return P+I+D+f
        //P=coeficientP*eroare
        //I=coeficientI*sumaErorilor
        //D=coeficientD*derivata
        //F=coeficientF*pozitieDorita

        //P(Proportional): reactioneaza la eroarea curenta; cu cat eroarea este mai mare, cu atat puterea aplicata motorului este mai mare
        //I(Integral): tine cont de toate erorile anterioare si corecteaza erorile mici
        //D(Derivative): incetineste motorul cand acesta se apropie rapid de tinta, reducand oscilatiile
        //F(Feedforward): aplica o putere estimata in functie de pozitia dorita, fara sa astepte aparitia unei erori
    }
    public void reseteaza() {
        sumaErorilor=0;
        eroareAnterioara=0;
    } //reseataza controller'u inainte de o simulare noua
}
