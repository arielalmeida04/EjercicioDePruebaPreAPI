package com.company.ejercicio1;

public class Guitarra implements InstrumentoMusical {

	private Afinar afinar;
	
	
	public Guitarra(Afinar afinar) {
		
		this.afinar = afinar;
	}

	@Override
	public String getSonido() 
{
	return "Sonido de una guitarra";
}

	@Override
	public String getAfinacion() {
	
	return "Guitarra - "+afinar.afinacion();
}


}
