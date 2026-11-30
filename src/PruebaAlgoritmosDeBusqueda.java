import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

class AlgoritmosDeBusqueda {

	private int divisiones = 0;
	private int recorridos = 0;

	
	public int busquedaBinaria(int[] arr, int datoBuscado) {
		int inicio = 0;
		int tamFinal = arr.length - 1;
		int medio;
		this.divisiones = 0;
		this.recorridos = 0;

		while (inicio <= tamFinal) {
			recorridos++;
			medio = (inicio + tamFinal) / 2;
			divisiones++;
			if (arr[medio] == datoBuscado) {
				return medio;
			} else if (arr[medio] > datoBuscado) {
				tamFinal = medio - 1;
			} else {
				inicio = medio + 1;
			}
		}

		return -1;
	}

	public int getDivisiones() {
		return divisiones;
	}
	public int getRecorridos() {
		return recorridos;
	}

	public int busquedaFuncionesHash(int[] array, int dataFind) {
		int tamaño = array.length;
		this.divisiones = 0;
		this.recorridos = 0;

		int capacidad = tamaño * 2 + 1;
		int[] tablaHash = new int[capacidad];
		int[] posiciones = new int[capacidad];

		for (int i = 0; i < capacidad; i++) {
			tablaHash[i] = -1;
		}

		for (int i = 0; i < tamaño; i++) {
			int posicion = array[i] % capacidad;

			while (tablaHash[posicion] != -1) {
				if (tablaHash[posicion] == array[i]) {
					break;
				}

				posicion = (posicion + 1) % capacidad;
			}

			if (tablaHash[posicion] == -1) {
				tablaHash[posicion] = array[i];
				posiciones[posicion] = i;
			}
		}
		int posicion = dataFind % capacidad;
		int inicio = posicion;

		while (tablaHash[posicion] != -1) {
			recorridos++;
			
			divisiones++;
			if (tablaHash[posicion] == dataFind) {
				return posiciones[posicion];
			}
			posicion = (posicion + 1) % capacidad;
			divisiones++;

			if (posicion == inicio) {
				break;
			}
		}
		divisiones++;
		return -1;
	}
}

public class PruebaAlgoritmosDeBusqueda {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random rm = new Random();

		int[] arr1 = new int[100];

		for (int i = 0; i < arr1.length; i++) {
			int n = rm.nextInt(100);
			arr1[i] += n;
		}

		

		AlgoritmosDeBusqueda ab = new AlgoritmosDeBusqueda();

		String opcion;

		do {
			System.out.println("\n===== MENU DE ALGORITMOS DE BUSQUEDA =====");
			System.out.println("1. Busqueda Binaria");
			System.out.println("2. Busqueda por Funciones Hash");
			System.out.println("3. Salir de el programa");
			System.out.print("Elije una opcion: ");
			opcion = sc.nextLine();

			switch (opcion) {
			case "1":
				System.out.println("\n==== BUSQUEDA BINARIA ====");
				Arrays.sort(arr1);
				long tInicio = System.nanoTime();
				System.out.print("Ingresa el numero que desesas buscar: ");
				byte num = sc.nextByte();
				int pos = ab.busquedaBinaria(arr1, num);
				System.out.println("La posicion del dato " + num + " es: " + pos);
				long tFin = System.nanoTime();
				System.out.println("El tiempo de ejecucion: " + (tFin - tInicio) + " Nanosegundos");
				System.out.println("La cantidad de divisiones es: " + ab.getDivisiones());
				System.out.println("La cantidad de recorridos es: " + ab.getRecorridos());
				sc.nextLine();
				break;

			case "2":

				System.out.println("\n----- BUSQUEDA POR FUNCIONES HASH -----");
				tInicio = System.nanoTime();
				System.out.print("Ingresa el numero que deseas buscar: ");
				byte num2 = sc.nextByte();
				int posHash = ab.busquedaFuncionesHash(arr1, num2);
				tFin = System.nanoTime();
				System.out.println("Numero " + num2 + " encontrado en las posicion: " + posHash);
				System.out.println("Tiempo de ejecucion del algoritmo: " + (tFin - tInicio) + " Nanosegundos");
				System.out.println("La cantidad de recorridos es: " + ab.getRecorridos());
				System.out.println("La cantidad de divisiones es: " + ab.getDivisiones());
				sc.nextLine();
				break;

			case "3":
				System.out.println("Saliendo del progama.....");
				break;

			default:
				System.out.println("Opcion no valida. Intenta otra vez!");
			}
		} while (opcion != "3");

	}

}
