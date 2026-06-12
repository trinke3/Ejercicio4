package org.example;

public interface VehiculoElectrico {

    double getCapacidadBateria();
    double getNivelCarga();

    void cargarBateria(double porcentaje);
}