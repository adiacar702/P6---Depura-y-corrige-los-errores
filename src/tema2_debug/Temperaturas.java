package tema2_debug;

import java.util.Scanner;

/**
 * Programa con errores para practicar la depuración. El programa pide una
 * temperatura y muestra si hace frío, calor o temperatura templada. Después,
 * repite mientras el usuario quiera continuar.
 */
public class Temperaturas {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		mostrarMensajeBienvenida();

		boolean continuar = true;

		while (continuar) {//false no se ejecuta
			double temperatura = pedirTemperatura(sc);
			mostrarResultado(temperatura);
			System.out.print("¿Desea introducir otra temperatura? (s/n): ");
			String respuesta = sc.next();

			// =="no" o =="NO" no se puede comparar en un string
			//depure muchas veces esta parte pero no mostraba bien el error simplemente no entraba nunca en el if
			if (respuesta.equalsIgnoreCase("n") || respuesta.equalsIgnoreCase("N")) {
				continuar = false;

			}
		}

		sc.close();
		System.out.println("Programa finalizado.");
	}

	public static void mostrarMensajeBienvenida() {
		System.out.println("Bienvenido al analizador de temperaturas.");
		System.out.println("Este programa indica si hace frío, calor o está templado.");
	}

	public static double pedirTemperatura(Scanner sc) {
		double t;
		do {
			System.out.print("Introduce la temperatura en grados: ");
			t = sc.nextDouble();
			if (t < -10 || t > 50) {//Error con el && no puede ser cierto ambos casos
				System.out.println("Temperatura fuera del rango permitido (-10 a 50).");
			}
		} while (t < -10 || t > 50);//Mismo error del &&
		return t;
	}

	public static void mostrarResultado(double temperatura) {
		if (temperatura < 15)
			System.out.println("Hace frío.");
		else if (temperatura >= 15 && temperatura < 30)
			System.out.println("Temperatura templada.");
		else if (temperatura >= 30)
			System.out.println("¡Hace mucho calor!");
		//el ultimo else no es necesario, si sobrepasa los rango de pedirTemperatura salta su mensaje
	}
}
