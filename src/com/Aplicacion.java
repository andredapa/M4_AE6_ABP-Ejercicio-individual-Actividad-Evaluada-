package com;

import com.clases.Empleado;
import com.clases.Gerente;
import com.clases.Director;


public class Aplicacion {

	public static void main(String[] args) {
		
		 Empleado emp1 = new Empleado("Alam Brito", "101E", 5000);
	     Gerente ger1 = new Gerente("Soila Corona", "102G", 15000, 200000);
	     Director dir1 = new Director("Elza Pato", "103D", 200000, 500000, 100000);
	     
	     emp1.mostrarInformacion();
	     ger1.mostrarInformacion();
	     dir1.mostrarInformacion();
	    		 
	

	}

}
