package com.tieda;

public class Moto extends Vehiculo {
	public Moto(String modelo) {
		super(modelo);
	}

	@Override
	public void reservar() {
		System.out.println("Reservando moto: " + modelo);
	}
}
