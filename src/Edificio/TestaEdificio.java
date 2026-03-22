package Edificio;

public class TestaEdificio {
    public static void main(String[] args){

        Edificio e = new Edificio("Residencial Sol", "Rua A");

        e.construirApartamento(101, 1);
        e.construirApartamento(202, 2);

        System.out.println(e);
    }
}