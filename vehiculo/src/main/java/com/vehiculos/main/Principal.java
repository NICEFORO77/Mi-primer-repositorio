package com.vehiculos.main;

import com.vehiculos.modelos.Auto;
import com.vehiculos.modelos.Moto;
import com.vehiculos.modelos.Vehiculo;

public class Principal {
    public static void main(String[] args) {
        System.out.println("=== PROGRAMA DE VEHÍCULOS (EJEMPLO POO) ===");

        Auto miAuto = new Auto("Nissan", "Skyline", 2024, 2);
        Moto miMoto = new Moto("Kawasaki", "Ninja", 2023, false);

        Vehiculo[] garage = { miAuto, miMoto };

        for (Vehiculo v : garage) {
            v.mostrarInfo();

            v.conducir();

            System.out.println("-----------------------------"); 
        }

    }
}
