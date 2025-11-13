package service;

import jakarta.jws.WebService;

@WebService(endpointInterface = "service.ICalculatrice")
public class Calculatrice implements ICalculatrice {

    @Override
    public double somme(double a, double b) {
        System.out.println("Appel à la méthode somme(" + a + ", " + b + ")");
        return a + b;
    }

    // Les autres méthodes seront ajoutées plus tard :

    @Override
    public double soustraction(double a, double b) {
        System.out.println("Appel à la méthode soustraction(" + a + ", " + b + ")");
        return a - b;

    }

    @Override
    public double multiplication(double a, double b) {
        System.out.println("Appel à la méthode multiplication(" + a + ", " + b + ")");
        return a * b;
    }

    @Override
    public double division(double a, double b) {
        System.out.println("Appel à la méthode division(" + a + ", " + b + ")");
        if (b == 0) throw new IllegalArgumentException("Division par zéro !");
        return a / b;
    }

}
