package com.tieda;


public class Coche extends Vehiculo {
    public Coche(String modelo) {
        super(modelo);
    }

    @Override
    public void reservar() {
        System.out.println("Reservando coche: " + modelo);
    }
}

