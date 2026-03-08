package com.vehiculos.modelos;
 //  HERENCIA
 
public class Auto extends Vehiculo { 

    private int puertas; 

    public Auto(String marca, String modelo, int anio, int puertas) {
        super(marca, modelo, anio); 
        this.puertas = puertas;
    }

    // 3. POLIMORFISMO (Sobrescritura de métodos):

    @Override 
    public void conducir() {
        System.out.println("Conduciendo el auto " + getMarca() + " con sus " + puertas + " puertas cerradas.");
    }

}
