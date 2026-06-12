package org.example;

public class Auto extends Vehiculo {

    protected double consumoCombustible; // litros/km
    protected double precioCombustible;

    public Auto(String marca, String modelo, int anio,
                double consumoCombustible, double precioCombustible) {
        super(marca, modelo, anio);
        this.consumoCombustible = consumoCombustible;
        this.precioCombustible = precioCombustible;
    }

    @Override
    public double calcularCostoViaje(double distancia) {
        return distancia * consumoCombustible * precioCombustible;
    }
}
