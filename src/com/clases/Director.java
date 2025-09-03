package com.clases;

public class Director extends Gerente{
	
	public int acciones;

	public Director(String nombre, String Id, int salarioBase, int bono, int acciones) {
		super(nombre, Id, salarioBase, bono);
		this.acciones = acciones; 
	}
	 @Override
	    public int salarioTotal() {
	        return super.salarioTotal() + acciones;
	    }
	
	@Override
	public void mostrarInformacion() {
		System.out.println("Director: " + getNombre());
		System.out.println("ID: " + getId());
		System.out.println("SalarioBase: $" + getSalarioBase());
		System.out.println("Acciones: $" + acciones);
		System.out.println("Salario Total: $" + salarioTotal() );
		System.out.println("--------------O---------------");
	}
}
