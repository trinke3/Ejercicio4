package org.example;

public class AutoElectrico extends Auto implements VehiculoElectrico {

    private double capacidadBateria; // kWh
    private double nivelCarga; // %
    private double costoPorKwh;

    public AutoElectrico(String marca, String modelo, int anio,
                         double consumoCombustible, double precioCombustible,
                         double capacidadBateria, double nivelCarga,
                         double costoPorKwh) {

        super(marca, modelo, anio, consumoCombustible, precioCombustible);
        this.capacidadBateria = capacidadBateria;
        this.nivelCarga = nivelCarga;
        this.costoPorKwh = costoPorKwh;
    }

    @Override
    public double calcularCostoViaje(double distancia) {
        double consumoEnergia = distancia * 0.15; // kWh/km
        return consumoEnergia * costoPorKwh;
    }

    @Override
    public double getCapacidadBateria() {
        return capacidadBateria;
    }

    @Override
    public double getNivelCarga() {
        return nivelCarga;
    }

    @Override
    public void cargarBateria(double porcentaje) {
        nivelCarga = Math.min(100, nivelCarga + porcentaje);
    }
}
