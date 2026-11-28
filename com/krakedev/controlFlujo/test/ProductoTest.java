package com.krakedev.controlFlujo.test;

import com.krakedev.controlFlujo.Producto;

public class ProductoTest {

	public static void main(String[] args) {
	
		Producto p1 = new Producto("Zucaritas", 12);
		

		p1 .setPrecio(-16);
		
		System.out.println(p1.calcularPrecioPromo(30));
		
	}

}
