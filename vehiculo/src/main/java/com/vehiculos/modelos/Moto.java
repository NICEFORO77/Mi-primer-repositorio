package com.vehiculos.modelos;

// HERENCIA
 
public class Moto extends Vehiculo { 

    private boolean tieneSidecar; 

    public Moto(String marca, String modelo, int anio, boolean tieneSidecar) {
        super(marca, modelo, anio); // Manda marca, modelo y año al padre
        this.tieneSidecar = tieneSidecar;
    }

    //POLIMORFISMO
    @Override 
    public void conducir() {
        String estado = tieneSidecar ? "con cayór" : "sin caer";
        System.out.println("Manejando la moto " + getMarca() + " de forma ágil " + estado + ".");
    }

}
