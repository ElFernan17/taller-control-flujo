package com.krakedev.controlFlujo.test;

import com.krakedev.controlFlujo.Estudiante;

public class EstudianteTest {

	public static void main(String[] args) {
		
		Estudiante e1 = new Estudiante("Fernando");
	
		e1.calificar(9);
		
		System.out.println("Nombre: " + e1.getNombre());
		System.out.println("Nota: " + e1.getNota());
		System.out.println("Resultado: " + e1.getResultado());
		
		Estudiante e2 = new Estudiante("Miranda");
		
		e2.calificar(7);
		
		System.out.println("Nombre: " + e2.getNombre());
		System.out.println("Nota: " + e2.getNota());
		System.out.println("Resultado: " + e2.getResultado());
		
	}

}
