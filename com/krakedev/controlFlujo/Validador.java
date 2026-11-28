package com.krakedev.controlFlujo;

public class Validador {

	public void validarEdad(int edad) {
	
		if(edad >= 18) {
			System.out.println("es mayor de edad: " + edad);
		} else if (edad >= 12 && edad < 18){
			System.out.println("es un adolecente: " + edad);
		} else if (edad > 0 && edad < 12) {
			System.out.println("es un niño: " + edad);
		} else {
			System.out.println("la edad es incorrecta" + edad);
		}
		
		
	}
	
}
