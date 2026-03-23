package org.example;

public class Client {
    public static void main(String[] args) {

        IAuto auto = new Klimaanlage(new Limousine());
        auto.zeigeDetails();
        System.out.println("\nfuer " + auto.gibKosten() + " Euro\n");

        auto = new Navigationssystem(new Seitenairbags(auto));
        auto.zeigeDetails();
        System.out.println("\nfuer " + auto.gibKosten() + " Euro\n");

        auto = new Navigationssystem(new Seitenairbags(new Cabrio()));
        auto.zeigeDetails();
        System.out.println("\nfuer " + auto.gibKosten() + " Euro\n");


        //nou
        IAuto suv = new Klimaanlage(new Ledersitze(new SUV())); //SUV - 45000, klimaanlage - +2000, Ledersitze +1500
        suv.zeigeDetails();
        System.out.println("\nfuer " + suv.gibKosten() + " Euro\n"); //48500
        IAuto suv2 = new Seitenairbags(suv);
        System.out.println(suv2.gibKosten() + " Euro\n");

    }
}