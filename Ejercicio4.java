/*
 * Nombre:Julio
 * Descripción:El usuario debe que poner gastos,se relaiza una suma de todo los gastos,luego una media tambien,si es mayor que 300 entonces tiene un descuento de 50€
 * Fecha:16/10/2025
 */
package MárquezOrtegaJulio26;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		String nombre;
		String apellidos;
		double importeGastado1;
		double importeGastado2;
		double importeGastado3;
		double importeGastado4;
		double GastoTotal;
		double Media;
		
		System.out.println("Dime su nombre");
		nombre = scanner.nextLine();
		System.out.println("Dime los apellidos");
		apellidos = scanner.nextLine();
		System.out.println("El primer importe gastado");
		importeGastado1 = scanner.nextDouble();
		System.out.println("El segundo importe gastado");
		importeGastado2 = scanner.nextDouble();
		System.out.println("El tercer importe gastado");
		importeGastado3 = scanner.nextDouble();
		System.out.println("El cuarto importe gastado");
		importeGastado4 = scanner.nextDouble();
		
		GastoTotal = importeGastado1 + importeGastado2 + importeGastado3 + importeGastado4;
		Media = importeGastado1 + importeGastado2 + importeGastado3 + importeGastado4 / 4;
		if(GastoTotal >= 300) {
			System.out.println("Nombre: " + nombre);
			System.out.println("Apellidos " + apellidos);
			System.out.println("Importe Gastado 1: " + importeGastado1);
			System.out.println("Importe Gastado 2:" + importeGastado2);
			System.out.println("Importe Gastado 3:" + importeGastado3);
			System.out.println("Importe Gastado 4:" + importeGastado4);
			
			System.out.println("Importe Medio: " + Media);
			
			System.out.println("Se le aplícara el descuento de 50€");
		}else {
			System.out.println("Nombre: " + nombre);
			System.out.println("Apellidos " + apellidos);
			System.out.println("Importe Gastado 1: " + importeGastado1);
			System.out.println("Importe Gastado 2:" + importeGastado2);
			System.out.println("Importe Gastado 3:" + importeGastado3);
			System.out.println("Importe Gastado 4:" + importeGastado4);
			
			System.out.println("Importe Medio: " + Media);
			
			System.out.println("Lo sentimos pero sus compras no han alcanzado los 300 euros de este mes,no tienes el descuento");
		}

	}

}
