/*
 * Nombre:Julio
 * Descripción:Que el usuario ponga dos números y que salga por pantalla cual es mayor,menor o igual
 * Fecha:08/10/2025
 */
package MárquezOrtegaJulio26;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		int num1;
		int num2;
		System.out.println("Selecciona el primer número: ");
		num1 = scanner.nextInt();
		
		System.out.println("Selecciona el segundo  número: ");
		num2 = scanner.nextInt();
		
		if (num1 == num2) {
			System.out.println("Los dos números son iguales");
		} else {
		if (num1 > num2) {
			System.out.println("El primer número es mayor que el segundo ");
			} else {
		if (num1 < num2) {
			System.out.println("El primer número es menor que el segundo ");
		}
}
}