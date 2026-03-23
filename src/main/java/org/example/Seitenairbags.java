package org.example;

public class Seitenairbags extends Ausstattung {
    public Seitenairbags(IAuto pIAuto) {
        super(pIAuto);
    }

    public void zeigeDetails() { // dekoriert die Details
        auto.zeigeDetails();
        System.out.print(", Seitenairbags");
    }

    public int gibKosten() { // dekoriert die Kosten
        return auto.gibKosten() + 1000;
    }
}