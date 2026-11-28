package com.krakedev.controlFlujo.test;

import com.krakedev.controlFlujo.Item;

public class ItemTest {

	public static void main(String[] args) {
		
		Item i1 = new Item();
		
		i1.setNombre("zucaritas");
		i1.setProductosActuales(20);
		
		i1.imprimir();
		
		i1.vender(5);
		
		i1.imprimir();
		
		i1.devolver(3);
		
		i1.imprimir();
		
		
		
		Item i2 = new Item();
		
		i2.setNombre("chocapik");
		i2.setProductosActuales(20);
		
		i2.imprimir();
		
		i2.vender(12);
		
		i2.imprimir();
		
		i2.devolver(5);
		
		i2.imprimir();

	}

}
