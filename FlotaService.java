package org.example;

import java.util.List;

public class FlotaService {

    public static Vehiculo buscarMasEconomico(List<Vehiculo> flota, double distancia) {

        Vehiculo mejor = null;
        double menorCosto = Double.MAX_VALUE;

        for (Vehiculo v : flota) {

            double costo = v.calcularCostoViaje(distancia); // POLIMORFISMO

            System.out.println(v.getInfo() + " -> Costo: " + costo);

            if (costo < menorCosto) {
                menorCosto = costo;
                mejor = v;
            }
        }

        return mejor;
    }
}
