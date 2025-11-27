package com.tieda;

import com.biblioteca.Alquilable;

public class VehiculoAlquilable extends Vehiculo implements Alquilable {
	public VehiculoAlquilable(String modelo) {
		super(modelo);
	}

	@Override
	public void reservar() {
		System.out.println("Reservando vehículo alquilable: " + modelo);
	}

	@Override
	public void alquilar() {
		// TODO Auto-generated method stub
		
	}

	

	/*blic void alquilar() {
		System.out.println("Alquilando vehículo: " + modelo);
	}*/
	
}
