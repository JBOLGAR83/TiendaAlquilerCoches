package com.tieda;

import com.biblioteca.Libro;

public class MainTienda {
	public static void main(String[] args) {
		// Reservar coches y motos
		Coche coche = new Coche("Toyota Corolla");
		Moto moto = new Moto("Yamaha MT-07");
		coche.reservar();
		moto.reservar();

		// Usar clase puente para alquilar vehículo
		VehiculoAlquilable cocheAlquilable = new VehiculoAlquilable("BMW Serie 3");
		cocheAlquilable.reservar();
		cocheAlquilable.alquilar();
		

		// También podemos alquilar libros desde la biblioteca
		Libro libro = new Libro("El Quijote");
		libro.alquilar();
	}
}
