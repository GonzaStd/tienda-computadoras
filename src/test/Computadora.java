package test;

public class Computadora {
	String marca; String modelo; int hilos; float frecuencia; int ram; String marcaGrafica; int vram; int cantAlmacenamiento; int precio; int ganancia;
	public Computadora(String marca, String modelo, int hilos, float frecuencia, int ram, String marcaGrafica, int vram, int cantAlmacenamiento, int precio, int ganancia) {
		this.marca = marca;
		this.modelo = modelo;
		this.hilos = hilos;
		this.frecuencia = frecuencia;
		this.ram = ram;
		this.marcaGrafica = marcaGrafica;
		this.vram = vram;
		this.cantAlmacenamiento = cantAlmacenamiento;
		this.precio = precio;
		this.ganancia = ganancia;

	}
	
	//String[][] computadoras new String[67][12]
	public Programa[] devolverProgramasCompatibles(Programa[] programasRecibidos) {
		Programa[] programasCompatibles = new Programa[programasRecibidos.length];
		int contadorCompatibles = 0;
		for (Programa programa : programasRecibidos) {
			boolean esCompatible = (this.hilos >= programa.hilos) && (this.frecuencia >= programa.frecuencia) && (this.ram >= programa.ram)
					&& (this.vram >= programa.vram) && (this.cantAlmacenamiento == programa.almacenamiento);
			if (esCompatible) {
				programasCompatibles[contadorCompatibles] = programa;
				contadorCompatibles++;
			}
		}
		
		return programasCompatibles;
		
	}

}
