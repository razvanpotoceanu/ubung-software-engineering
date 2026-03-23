package org.example;

public class SUV implements IAuto {
    public void zeigeDetails() {
        System.out.print("SUV");
    }

    public int gibKosten() {
        return 45000;
    }
}