package test;

public class Principal {
	static String[][] computadorasTotal = { 
				{"Asus","Zenbook UX330", "Athlon 3000G","2","3.5f","1","Gigabyte","Geforce GT1030","1","80","20000","3000"},
				{"Lenovo","Thinkpad x1", "Ryzen 3","4","3.6f","2", "MSI","Geforce GT710","2","500","55000","4000"},
				{"Dell","XPS 13", "Core i5-10400F","6","2.9f","4","Zotac","Geforce GT730","1","240","45000","6000"},
				{"HP","Spectre X360","Ryzen 5 3600","6","3.8f","2","Asus","Geforce GT1030","2","160","35000","4000"},
				{"Acer","Aspire S","Core i5-10600K","6","3.8f","4","MSI","GeForce GT1030","2","500","40000","5000"},
				{"Apple","Macbook pro","Core i7-10700F","8","4.8f","16","MSI","GTX1650","6","1000","150000","25000"},
				{"MSI","GE62VR","Ryzen 5 3600X","6","4.0f","16","Red Dragon","RX580","8","1000","145000","15000"},
				{"Samsung","Notebook 7","Core i7-10700F","8","2.9f","16","Asus","RX6800","16","500","160000","18000"},
				{"Microsoft","Surface book","Core i7-10700K","8","3.8f","32", "Zotac","RTX3080","12","500","250000","23000"},
				{"Toshiba","Satellite 5","Ryzen 7 3700X","8","3.6f","16","Asus","RX570","4","240","120000","16000"},
				{"Lenovo","Thinkpad edge E560","Core i9-10850K","10","3.6f","16","Asus","RTX3070","8","2000","300000","28000"},
				{"Lenovo","Thinkpad carbon","Ryzen 7 5800X","8","3.6f","8","MSI","RTX3060","8","1000","200000","20000"},
				{"Asus","Zenbook 3","Ryzen 9 3900X","12","3.8f","16","Zotac","RTX3060 XLR8","12","2000","260000","26000"},
				{"Asus","Transformer 3 mini","Ryzen 9 5900X","12","3.7f","32","MSI","RX6700","12","3000","180000","12000"},
				{"Asus","PRO B9440","Ryzen 9 3950X","16","3.5f","16","Gigabyte","RX5600","6","1000","160000","15000"},
				{"Asus","N550JV","Ryzen 9 5950X","16","3.4f","8","Gigabyte","RTX3080 Ti","12","2000","420000","45000"},
				{"Dell","Infinity","Core Duo T2400","2","1.83f","2","MSI","550 Pulse","2","80","15000","2000"},
				{"Dell","Alienware","Ryzen Threadripper 3970X","32","4.5f","64","MSI","RX6800","16","4000","230000","22000"},
				{"Dell","XPS 15","Core DUO ULV U2500","2","1.2f","2","AMD","Radeon HD7950","3","160","11000","1500"},
				{"Dell","Latitude E7250","Dual Core Xeon LV 2.0","2","2","1","Nvidia","Geforce GTX580","1.5f","40","10000","900"},
				{"HP","Elitebook x360","Quad Core XEON E5310","4","1.6f","2","AMD","Radeon R7 370","2","80","13000","1000"},
				{"HP","Chromebook","Quad Core Xeon X5355","4","2.67f","4","NVidia","Quadro P1000","4","320","20000","2500"},
				{"Acer","Aspire E", "Core 2 Duo E6400","2","2.13f","2","Nvidia","Geforce GTX750","1","160","18000","2000"},
				{"Acer","Predator", "Intel Core i9-10900X","10","3.7f","16","Nvidia","Tesla C2070","6","6000","480000","50000"},
				{"Acer","Swift", "Core 2 Duo T5270","2","1.4f","4","AMD","Radeon Pro 555X","2","160","14000","3000"},
				{"Apple","Macbook Air","Core 2 Extreme QX6850","4","3","8","AMD","Radeon RX480","8","320","80000","4000"},
				{"MSI","Titan","Core i5-8259U","8","2.3f","8","Nvidia","Geforce GTX480M","4","500","66000","3200"},
				{"MSI","GS60 Ghost Pro","Core i5-8500B","6","3","4","AMD FirePro W9000","6","1000","44000","4000"},
				{"MSI","GE72 Apache Pro","Core i5-8265U","8","3.9f","4","AMD","Radeon RX Vega M GL870","4","1000","56000","5000"},
				{"Samsung","Chromebook plus","Core i5-8365U","4","1.6f","8","AMD","Radeon R9 285","2","320","36000","3500"},
				{"Samsung","Notebook 9","Core i7-8700T","6","2.4f","16","Nvidia","Geforce GTX1060","5","500","78000","6000"},
				{"Samsung","ATIV Book 9","Core i7-8559U","4","2.7f","8","AMD","Radeon RX580","4","1000","68000","4000"},
				{"Microsoft","Surface pro 4","Core i9-9900T","16","2.1f","16","AMD","FirePro W9100","16","8000","145000","9000"},
				{"Toshiba","Tecra","Ryzen 3 1100","4","3.2f","8","Nvidia","Quadro M5500","8","2000","95000","7000"},
				{"Toshiba","Satellite","Ryzen 5 1500","6","3.2f","8","Nvidia","Tesla M40","12","3000","120000","10000"},
				{"Toshiba","Kirabook","Core i7-3667U","2","2","4","Nvidia","Geforce GTX780","3","1000","77000","6500"},
				{"HP","Envy 15","Ryzen 3 1200X","4","3.4f","8","AMD","Radeon R9 290","4","1000","88000","7500"},
				{"HP","Pavilion","Core i5-3610ME","2","2.7f","8","Nvidia","Quadro P3200","6","500","91000","8000"},
				{"Dell","Resistencia","Core i5-3570T","4","2.3f","16","Nvidia","Geforce GTX880M","16","1000","65000","5000"},
				{"Dell","Inspiron 300","Ryzen 5 1400X","4","3.5f","8","AMD","Radeon R9 Nano","4","1000","80000","6000"},
				{"Dell","Inspiron 500","Core i3-3217UE","2","1.6f","4","AMD","Radeon RX5500","4","500","40000","4000"},
				{"Apple","Mac mini", "Core i7-8709G","4","3.1f","4","Nvidia","Geforce GTX Titan","6","1000","160000","18000"},
				{"Apple","IMac","Core i7-8809G","8","4.2f","8","Nvidia","Quadro P4000","16","2000","280000","26000"},
				{"Apple","IMac PRO","Core i9-10980XE","36","3","128","Nvidia Quadro RTX 8000","48","8000","680000","95000"},
				{"Samsung","Flash","Ryzen 7 1700X","8","3.4f","8","Nvidia","Geforce GTX970","4","2000","150000","18000"},
				{"Samsung","Odyssey", "Ryzen 7 1800X","16","3.6f","16","Nvidia","Titan Pascal","12","1000","240000","23000"},
				{"Acer","Spin","Core i5-1030G4","4","0.7f","4","Nvidia","Geforce GTX1060","6","2000","60000","8000"},
				{"Acer","Verizon","Core i5-1038NG7","4","2","4","Nvidia","Grid M60-1Q","1","80","42000","7000"} 
			};
	
	static String[][] programasTotal =
		{
			{"Microsoft Flight Simulator 2020","16","3.6f","32","16","150"},
			{"Cyberpunk 2077","8","3.6f","16","6","70"},
			{"Watch Dogs Legion","6","2.8f","16","6","45"},
			{"Final Fantasy XV: Windows Edition","8","3.5f","16","6","100"},
			{"The Witcher 3","8","3.4f","8","2","40"},
			{"Battlefield 5","4","3.5f","12","6","85"},
			{"Metro Exodus","8","3.5f","8","6","90"},
			{"Crysis 3","4","2.6f","4","1","50"},
			{"Arma 3","4","3.2f","6","2","30"},
			{"Call Of Duty: Black Ops Cold War","12","3.7f","16","8","120"},
			{"Red Dead Redemption 2","8","3.5f","12","6","180"},
			{"Half Life: Alyx","4","2.6f","12","6","95"},
			{"Counter Strike 1.6","1","0.5f","0.256f","0.032f","1"},
			{"AOE: Definitive edition","2","2","4","2","3"},
			{"League of legends","2","2","2","2","15"},
			{"Minecraft","4","3.2f","4","2","4"},
			{"Blender","2","1.6f","8","1","16"},
			{"3Ds Max 2022","4","2.5f","8","4","9"},
			{"Autodesk Maya 2022","8","4","4","4","5"},
			{"Autocad 2022","4","2.5f","16","4","10"},
			{"Photoshop 2021","4","2","8","2","5"},
			{"Adobe Premiere Elements 2021","4","3.6f","32","4","8"},
			{"Adobe After Effects 2020","4","3.6f","32","2","5"},
			{"Avid Pro Tools 2019","8","3.6f","64","1","15"},
			{"Android Studio","2","2.6f","9","2","4"},
			{"Visual Studio .NET","2","1.6f","1","1","10"},
			{"Eclipse","1","1.2f","4","1","0.15f"},
			{"Google Chrome","1","1","0.256f","1","0.6f"},
			{"Microsoft Office","2","1.6f","4","1","1"},
			{"AVG Free","1","1.5f","0.5","1","1.4f"} 
		};
	


				
	public static void main(String[] args) {
		boolean salir = false;
		Entrada e = new Entrada();
		int opcion = mostrarMenuDevolverOpcion(e);
		do {
			salir = ejecutarAccion(e, opcion);
		}
		while(!salir);
	}
	
	
	private static Computadora convertirComputadora(String[] datos) {
		String marca; String modelo; String procesador; int hilos; float frecuencia; int ram; String marcaGrafica; String modeloGrafica; int vram; int cantAlmacenamiento; int precio; int ganancia;
		marca = datos[0];
		modelo = datos[1];
		procesador = datos[2];
		hilos = Integer.parseInt(datos[3]);
		frecuencia = Float.parseFloat(datos[4]);
		ram = Integer.parseInt(datos[5]);
		marcaGrafica = datos[6];
		modeloGrafica = datos[7];
		vram = Integer.parseInt(datos[8]); // Exception in thread "main" java.lang.NumberFormatException: For input string: "1.5f"
		// Pero el 1.5f es de un programa no una computadora. No encuentro en donde se cruzan.
		cantAlmacenamiento = Integer.parseInt(datos[9]);
		precio = Integer.parseInt(datos[10]);
		ganancia = Integer.parseInt(datos[11]);

		
		return new Computadora(marca, modelo, procesador, hilos, frecuencia, ram, marcaGrafica, modeloGrafica, vram, cantAlmacenamiento, precio, ganancia);
		
	}
	
	private static Computadora[] obtenerComputadoras(String[][] computadorasTotal) {
		Computadora[] computadoras = new Computadora[computadorasTotal.length];
		for (int i=0; i<computadorasTotal.length; i++) {
			String[] datosCompu = computadorasTotal[i];
			computadoras[i] = convertirComputadora(datosCompu);
		}
		return computadoras;
	}
	
	private static Programa convertirPrograma(String[] datosPrograma) {
		String nombre; int hilos; float frecuencia; int ram; int vram; int almacenamiento;
		nombre = datosPrograma[0];
		hilos = Integer.parseInt(datosPrograma[1]);
		frecuencia = Float.parseFloat(datosPrograma[2]);
		ram = Integer.parseInt(datosPrograma[3]);
		vram = Integer.parseInt(datosPrograma[4]);
		almacenamiento = Integer.parseInt(datosPrograma[5]);

		
		return new Programa(nombre, hilos, frecuencia, ram, vram, almacenamiento);
		
	}
	
	private static Programa[] obtenerProgramas(String[][] programasTotal) {
		Programa [] programas = new Programa[programasTotal.length];
		for (int i=0; i<programasTotal.length; i++) {
			String[] datos = programasTotal[i];
			programas[i] = convertirPrograma(datos);
		}
		return programas;
	}
	
	
	private static boolean ejecutarAccion(Entrada e, int opcion) {
		Computadora[] computadoras = obtenerComputadoras(computadorasTotal);
		System.out.println(computadoras);
		Programa[] programas = obtenerProgramas(programasTotal);
		boolean deseaSalir = false;
		switch(opcion) {
			case 1:
				devolverComputadoraEconomica(computadoras);
			case 2:
				devolverComputadoraCara(computadoras);
			case 3:
				Programa[] programasUsuario = seleccionarProgramas(e, programas);
				Computadora[] computadorasAptas = devolverComputadorasAptas(computadoras, programasUsuario);
				mostrarComputadoras(computadorasAptas);
			case 4:
				Computadora computadora = seleccionarComputadora(e, computadoras);
				computadora.devolverProgramasCompatibles(programas);
			case 5:
				deseaSalir = true;
		}
		return deseaSalir;
	}

	

	private static void mostrarComputadoras(Computadora[] computadoras) {
		for(int i=0; i<computadoras.length; i++) {
			System.out.println("Computadora Nº" + i + 1);
			computadoras[i].mostrarDatos();
			System.out.println("");
		}
		
	}


	private static Computadora[] devolverComputadorasAptas(Computadora[] computadoras, Programa[] programasUsuario) {
		Computadora[] computadorasAptas = new Computadora[computadoras.length];
		int contadorAptas = 0;
		for (Computadora compu : computadoras) {
			if(compu.programasCompatibles(programasUsuario)) {
				computadorasAptas[contadorAptas] = compu;
				contadorAptas++;
			}
		}
		return computadorasAptas;
	}


	private static Programa seleccionarPrograma(Entrada e, Programa[] programas) {
		for(int i=0; i<programas.length; i++) {
			int itemVisible = i+1;
			System.out.println(itemVisible + 1 + ") " + programas[i].nombre);
		}
		int numeroSeleccion = e.ingresarEntero(1, programas.length);
		return programas[numeroSeleccion-1];
	}
	
	private static Programa[] seleccionarProgramas(Entrada e, Programa[] programas) {
		boolean terminado = false;
		Programa[] programasSeleccionados = new Programa[programas.length];
		int i = 0;
		do {
			Programa programa = seleccionarPrograma(e, programas);
			programasSeleccionados[i] = programa;
			System.out.println("Queres elegir otro? 0: No, 1: Si");
			int respuesta = e.ingresarEntero(0, 1);
			if (respuesta == 0) {
				terminado = true;
			}
		} while(!terminado);
		return programasSeleccionados;
	}
	
		
	private static Computadora seleccionarComputadora(Entrada e, Computadora[] computadoras) {
		mostrarComputadoras(computadoras);
		int numeroSeleccion = e.ingresarEntero(1, computadoras.length);
		return computadoras[numeroSeleccion-1];
	}
	


	private static Computadora devolverComputadoraCara(Computadora[] computadoras) {
		Computadora compuMayor = null;
		int ultimoPrecio = 0;
		for (Computadora compu: computadoras) {
			if (compu.precio > ultimoPrecio) {
				ultimoPrecio = compu.precio;
				compuMayor = compu;
			}
		}
		return compuMayor;
		
	}


	private static Computadora devolverComputadoraEconomica(Computadora[] computadoras) {
		Computadora compuMenor = null;
		int ultimoPrecio = 0;
		for (Computadora compu: computadoras) {
			if (compu.precio < ultimoPrecio) {
				ultimoPrecio = compu.precio;
				compuMenor = compu;
			}
		}
		return compuMenor;
		
	}


	public static int mostrarMenuDevolverOpcion(Entrada e) {
		System.out.println("1) Computadora mas economica");
		System.out.println("2) Computadora mas cara");
		System.out.println("3) Computadora segun necesidades del cliente");
		System.out.println("4) Mostrar programas que pueden correr en computadora seleccionada");
		System.out.println("5) Salir");
		return e.ingresarEntero(1, 5);
	}

}
