package com.krakedev.controlFlujo.test;

import com.krakedev.controlFlujo.Validacion;

public class ValidacionTest {

	public static void main(String[] args) {

		Validacion v1 = new Validacion();
		
		
		System.out.println(v1.validarMonto(30));
		System.out.println(v1.validarMonto(-10));
		
	}

}
