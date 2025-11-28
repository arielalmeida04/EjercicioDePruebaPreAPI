package com.company.ejercicio1;

public class Piano  implements InstrumentoMusical {

	private Afinar afinar;//Establezco una variable para empezar la inyeccion de dependecia
	
	
	public Piano() {}
	
	//La creo en el constructor
	public Piano(Afinar afinar) {
		this.afinar = afinar;
	}

	
	@Override
	public String getSonido() {
		return "sonido piano";
	}

	@Override
	public String getAfinacion() {
		
		return "Piano - "+afinar.afinacion();
	}

}
