package com.tieda;


public abstract class Vehiculo implements Reservable {
    protected String modelo;

    public Vehiculo(String modelo) {
        this.modelo = modelo;
    }

    public String getModelo() { return modelo; }
}

