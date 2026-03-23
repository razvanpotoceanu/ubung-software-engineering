package org.example;

public class Ledersitze extends Ausstattung {
    public Ledersitze(IAuto pIAuto) {
        super(pIAuto);
    }

    public void zeigeDetails() { // hier wir dekorieren die Details
        auto.zeigeDetails();
        System.out.print(", Ledersitze");
    }

    public int gibKosten() { // hier wir dekorieren die Kosten
        return auto.gibKosten() + 2000;
    }
}
