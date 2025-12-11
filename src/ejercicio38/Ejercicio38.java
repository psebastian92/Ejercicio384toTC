package ejercicio38;

import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio38 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		ArrayList<String> listaNombres = new ArrayList<>();
		ArrayList<Integer> listaEdades = new ArrayList<>();

		// Solicitud de cantidad de usuarios
		System.out.println("Cuantos usuarios quiere ingresar?");
		int cantUsuarios = entrada.nextInt();

		// Solicitud y Guardado de nombres y edades
		for (int i = 0; i < cantUsuarios; i++) {
			System.out.println("Ingrese el nombre del usuario: ");
			listaNombres.add(entrada.next());

			System.out.println("Ingrese la edad del usuario: ");
			listaEdades.add(entrada.nextInt());
		}

		// Aplicar el algoritmo de ordenamiento burbuja ASCENDENTE
		for (int i = 0; i < (listaEdades.size() - 1); i++) {
			for (int j = 0; j < (listaEdades.size() - i - 1); j++) {
				if (listaEdades.get(j) > listaEdades.get(j + 1)) {
					// Intercambiar los elementos de numero
					int temporalNumero = listaEdades.get(j);

					int SegundoElementoNumero = listaEdades.get(j + 1);

					listaEdades.set(j, SegundoElementoNumero); // lista.set(posicion en la lista, nuevo dato)
					listaEdades.set(j + 1, temporalNumero);

					// Intercambiar los elementos de strings, SEGUN los numeros
					String temporalString = listaNombres.get(j);

					String SegundoElementoString = listaNombres.get(j + 1);

					listaNombres.set(j, SegundoElementoString); // lista.set(posicion en la lista, nuevo dato)
					listaNombres.set(j + 1, temporalString);
				}
			}
		}

		System.out.println("\nLista ordenada ascendentemente: ");
		for (int i = 0; i < cantUsuarios; i++) {
			System.out.println("Nombre en la posicion: " + i);
			System.out.println(listaNombres.get(i));

			System.out.println("Edad en la posicion: " + i);
			System.out.println(listaEdades.get(i));

			System.out.println("");
		}

		// Aplicar el algoritmo de ordenamiento burbuja DESCENDENTE
		for (int i = 0; i < (listaEdades.size() - 1); i++) {
			for (int j = 0; j < (listaEdades.size() - i - 1); j++) {
				if (listaEdades.get(j) < listaEdades.get(j + 1)) {
					// Intercambiar los elementos de numero
					int temporalNumero = listaEdades.get(j);

					int SegundoElementoNumero = listaEdades.get(j + 1);

					listaEdades.set(j, SegundoElementoNumero); // lista.set(posicion en la lista, nuevo dato)
					listaEdades.set(j + 1, temporalNumero);

					// Intercambiar los elementos de strings, SEGUN los numeros
					String temporalString = listaNombres.get(j);

					String SegundoElementoString = listaNombres.get(j + 1);

					listaNombres.set(j, SegundoElementoString); // lista.set(posicion en la lista, nuevo dato)
					listaNombres.set(j + 1, temporalString);
				}
			}
		}
		
		System.out.println("\nLista ordenada descendentemente: ");
		for (int i = 0; i < cantUsuarios; i++) {
			System.out.println("Nombre en la posicion: " + i);
			System.out.println(listaNombres.get(i));

			System.out.println("Edad en la posicion: " + i);
			System.out.println(listaEdades.get(i));

			System.out.println("");
		}

	}

}
