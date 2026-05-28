package test;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Entrada {
	Scanner s = new Scanner(System.in);

	public int ingresarEntero(int min, int max) {
		boolean error = false;
		int n = 0;
		do {
			try {
				n = s.nextInt();
				if (n<min || n>min) {
					System.out.println("Por favor ingrese un numero entre" + min + " y " + max);
					error = true;
				}			
			} catch (InputMismatchException e) {
				System.out.println("Ingrese un numero entero");
				error = true;
			} finally {
				s.nextLine();
				if (error) {
					System.out.println("Por favor, vuelva a intentarlo.");
				}
			}
		} while (error);
			return n;
	}
	
	public void cerrarScanner() {
		s.close();
	}

}
