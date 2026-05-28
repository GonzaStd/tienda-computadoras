package test;

public class Computadora {
	String marca; String modelo; String procesador; int hilos; float frecuencia; int ram; String marcaGrafica; String modeloGrafica; int vram; int cantAlmacenamiento; int precio; int ganancia;
	public Computadora(String marca, String modelo, String procesador, int hilos, float frecuencia, int ram, String marcaGrafica, String modeloGrafica, int vram, int cantAlmacenamiento, int precio, int ganancia) {
		this.marca = marca;
		this.modelo = modelo;
		this.procesador = procesador;
		this.hilos = hilos;
		this.frecuencia = frecuencia;
		this.ram = ram;
		this.marcaGrafica = marcaGrafica;
		this.modeloGrafica = modeloGrafica;
		this.vram = vram;
		this.cantAlmacenamiento = cantAlmacenamiento;
		this.precio = precio;
		this.ganancia = ganancia;

	}
	
	public Programa[] devolverProgramasCompatibles(Programa[] programas) {
		Programa[] programasCompatibles = new Programa[programas.length];
		int contadorCompatibles = 0;
		for (Programa programa : programas) {
			boolean esCompatible = this.programaCompatible(programa);
			if (esCompatible) {
				programasCompatibles[contadorCompatibles] = programa;
				contadorCompatibles++;
			}
		}
		
		return programasCompatibles;
		
	}
	
	public boolean programaCompatible(Programa programa) {
		boolean esCompatible = (this.hilos >= programa.hilos) && (this.frecuencia >= programa.frecuencia) && (this.ram >= programa.ram)
				&& (this.vram >= programa.vram) && (this.cantAlmacenamiento == programa.almacenamiento);
		return esCompatible;
	}
	
	public boolean programasCompatibles(Programa[] programas) {
		int contadorCompatibles = 0;
		for (Programa programa : programas) {
			boolean esCompatible = this.programaCompatible(programa);
			if (esCompatible) {
				contadorCompatibles++;
			}
		}
		return (contadorCompatibles == programas.length);
	}

	public void mostrarDatos() {
		System.out.println(marca + "\n" + modelo + "\n" + procesador + "\n" + hilos + "\n" + frecuencia + "\n" + ram + "\n" + marcaGrafica + "\n" + 
				modeloGrafica + "\n" + vram + "\n" + cantAlmacenamiento + "\n" + precio + "\n" + ganancia);
		
	}

}
