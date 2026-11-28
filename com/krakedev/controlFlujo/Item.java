package com.krakedev.controlFlujo;

public class Item {

	private String nombre;
	private int productosActuales;
	private int productosDevueltos;
	private int productosVendidos;
	
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getProductosActuales() {
		return productosActuales;
	}
	public void setProductosActuales(int productosActuales) {
		this.productosActuales = productosActuales;
	}
	public int getProductosDevueltos() {
		return productosDevueltos;
	}
	public void setProductosDevueltos(int productosDevueltos) {
		this.productosDevueltos = productosDevueltos;
	}
	public int getProductosVendidos() {
		return productosVendidos;
	}
	public void setProductosVendidos(int productosVendidos) {
		this.productosVendidos = productosVendidos;
	}
	
	
	public void imprimir() {
	
		System.out.println("------------------------");
		System.out.println("producto: "+nombre);
		System.out.println("productos actuales: "+productosActuales);
		System.out.println("productos vendidos: "+productosVendidos);
		System.out.println("productos devueltos: "+productosDevueltos);
		
	}
	
	public void vender(int productosVendidos) {
		
		this.productosVendidos =+ productosVendidos;
		productosActuales = productosActuales - productosVendidos;
		
	}
	
	public void devolver(int productosDevueltos) {
		
		this.productosActuales = this.productosActuales + productosDevueltos;
		this.productosVendidos = this.productosVendidos - productosDevueltos;
		this.productosDevueltos = this.productosDevueltos + productosDevueltos;
		
	}
	
	
	
	
}
