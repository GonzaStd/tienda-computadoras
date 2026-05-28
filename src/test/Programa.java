package test;

public class Programa {
	//Nombre del programa - Hilos del procesador - Frecuencia - RAM - VRAM - Almacenamiento
	String nombre; int hilos; float frecuencia; int ram; int vram; int almacenamiento;
	public Programa(String nombre, int hilos, float frecuencia, int ram, int vram, int almacenamiento) {
		this.nombre = nombre;
		this.hilos = hilos;
		this.frecuencia = frecuencia;
		this.ram = ram;
		this.vram = vram;
		this.almacenamiento = almacenamiento;
	}
}
