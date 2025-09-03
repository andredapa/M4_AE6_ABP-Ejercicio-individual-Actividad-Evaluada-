package com.clases;

public class Empleado {
	
	private String nombre;
	private String Id;
	private int salarioBase;
	
	public Empleado(String nombre, String Id, int salarioBase) {
		this.nombre = nombre;
		this.Id = Id;
		this.salarioBase = salarioBase;
		
	}
	public int salarioTotal() {
		return salarioBase * 160; 
	}
	public void mostrarInformacion() {
		System.out.println("Nombre: " + nombre);
		System.out.println("Id: " + Id);
		System.out.println("Salario Base: $" + salarioBase);
	    System.out.println("Salario total: $" + salarioTotal());
	    System.out.println("-----------------o----------------");
		
	
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getId() {
		return Id;
	}
	public void setId(String Id) {
		this.Id = Id;
	}
	public int getSalarioBase() {
		return salarioBase;
	}
	public void setSalarioBase(int salarioBase) {
		this.salarioBase = salarioBase;
	}
		
	
}
