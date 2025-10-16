/*
 * Nombre:Julio
 * Descripción:El usuario debe que pedir su edad ,nota y nombra,si cumple los requisitos como que es mayor de edad y su nota es mayor o igual que 7 puede pasar pero si no cumple ninguna de las dos condiciones no puede pasar 
 * Fecha:08/10/2025
 */
package MárquezOrtegaJulio26;

import java.util.Scanner;

public class ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		String nombre;
		int edad;
		double nota;
		
		System.out.println("Pideme el nombre ");
		nombre = scanner.next();
		System.out.println("Dime tu edad ");
		edad = scanner.nextInt();
		System.out.println("Dime la nota");
		nota = scanner.nextDouble();
		
		if (edad >= 18 && nota >= 7) {
			System.out.println(nombre +" ,usted ha sido admitido en el curso, cumple las condiciones requeridas");
		}else {
			System.out.println(nombre + " lo sentimos,pero no has sido admitido por no cumplir los requisitos mínimos ");
		}
	}

}
