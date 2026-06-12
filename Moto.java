package org.example;

public class Moto extends Vehiculo {

    private double consumoCombustible;
    private double precioCombustible;

    public Moto(String marca, String modelo, int anio,
                double consumoCombustible, double precioCombustible) {
        super(marca, modelo, anio);
        this.consumoCombustible = consumoCombustible;
        this.precioCombustible = precioCombustible;
    }

    @Override
    public double calcularCostoViaje(double distancia) {
        // más eficiente (ejemplo)
        return distancia * consumoCombustible * precioCombustible * 0.7;
    }
}