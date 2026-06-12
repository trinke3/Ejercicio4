package org.example;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Vehiculo> flota = new ArrayList<>();

        flota.add(new Auto("nissan", "kicks", 2026, 0.08, 4000));
        flota.add(new Moto("Yamaha", "FZ", 2023, 0.04, 4000));
        flota.add(new AutoElectrico("Tesla", "Model 1", 2021,
                0, 0, 75, 80, 5000));

        double distancia = 100;

        Vehiculo mejor = FlotaService.buscarMasEconomico(flota, distancia);

        System.out.println("\nVehículo más económico:");
        System.out.println(mejor.getInfo());
    }
}