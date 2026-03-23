package org.example;

public class Navigationssystem extends Ausstattung {
    public Navigationssystem(IAuto pIAuto) {
        super(pIAuto);
    }

    public void zeigeDetails() { // "dekoriert" die Details
        auto.zeigeDetails();
        System.out.print(", Navigationssystem");
    }

    public int gibKosten() { // "dekoriert" die Kosten
        return auto.gibKosten() + 2500;
    }
}
