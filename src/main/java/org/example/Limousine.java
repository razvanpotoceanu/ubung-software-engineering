package org.example;

public class Limousine implements IAuto {
    public void zeigeDetails() {
        System.out.print("Limousine");
    }

    public int gibKosten() {
        return 35000;
    }
}
