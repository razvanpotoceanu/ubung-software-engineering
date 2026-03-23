package org.example;

public class Cabrio implements IAuto {
    public void zeigeDetails() {
        System.out.print("Cabrio");
    }

    public int gibKosten() {
        return 50000;
    }
}