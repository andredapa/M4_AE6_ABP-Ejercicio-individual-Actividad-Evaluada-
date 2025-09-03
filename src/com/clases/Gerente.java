package com.clases;

public class Gerente extends Empleado {
	
	private int bono;

	public Gerente(String nombre, String Id, int salarioBase, int bono) {
		super(nombre, Id, salarioBase);
		this.bono = bono;
	}
     
	
	
	    public int getBono() {
		return bono;
	}



	public void setBono(int bono) {
		this.bono = bono;
	}



		public int salarioTotal() {
	        return (getSalarioBase() * 160 ) + bono;
	    }
	 
	 @Override
	 public void mostrarInformacion() {
	        System.out.println("Gerente: " + getNombre());
	        System.out.println("ID: " + getId());
	        System.out.println("Salario Base por hora: $" + getSalarioBase());
	        System.out.println("Bono: $" + getBono());
	        System.out.println("Salario Total: $" + salarioTotal());
	        System.out.println("-----------------------------");
	        }

}
