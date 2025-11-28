package com.company.ejercicio1;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MiAppSpring {

	//Cargar configuracion de spring desde un archivo xml
	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = 
				new ClassPathXmlApplicationContext("applicationContext.xml");
		

		InstrumentoMusical instrumento = context.getBean("miInstrumento", InstrumentoMusical.class);
		System.out.println(instrumento.getSonido());
		System.out.println(instrumento.getAfinacion());
		
		
		//Generamos la dependencia para mostrar los objetos creados
		Bateria bt = context.getBean("DIBateria",Bateria.class);
		System.out.println(bt.getSonido());
		System.out.println(bt.getAfinacion());
		
		
		
		context.close();//Cerramos el contexto del Spring
	}
}