package com.company.ejercicio1;

public class Bateria implements InstrumentoMusical {

	private Afinar afinar;
	
	
	
	public Bateria() {
	}

	//inyeccion por dependencia por SETTER
	public void setAfinar(Afinar afinar) {
		this.afinar = afinar;
	}


	@Override
	public String getSonido() {
		
		return "Sonido bateria";
	}

	@Override
	public String getAfinacion() {
		
		return "Bateria - "+afinar.afinacion();
	}

}
