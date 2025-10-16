package MárquezOrtegaJulio26;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		String nombre;
		int edad;
		String apellido;
		
		System.out.println("Dime su edad ");
		edad = scanner.nextInt();
		
		if (edad < 18) {
			System.out.println("No tienes la edad requerida para realizar estos estudios");
		}else {
			if (edad > 18) {
				System.out.println("Dime su nombre");
				nombre = scanner.nextLine();
				System.out.println("Dime tus apellidos");
				apellido = scanner.nextLine();
			}
		}
		System.out.println("Nombre: " + nombre);
		System.out.println("Apellidos: " + apellido);
		System.out.println("Edad: " + edad);
		System.out.println("Usted ha sido admitido");
	}

}
