package MárquezOrtegaJulio26;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		String nombre;
		String apellidos;
		String CicloFormativo;
		int nota;
		String notaCuan;
		System.out.println("Dime el nombre");
		nombre = scanner.nextLine();
		
		System.out.println("Dime los apellidos");
		apellidos = scanner.nextLine();
		
		System.out.println("Dime cual es tu ciclo formativo ");
		CicloFormativo = scanner.nextLine();
		
		System.out.println("La nota ");
		nota = scanner.nextInt();
		
		if (nota < 4) {
			notaCuan = "Insuficiente";
		}else {
			if (nota > 5) {
				notaCuan = "Suficiente";
			} else {
				if (nota > 6) {
					notaCuan = "Bien";
				}else {
					if (nota > 7 && nota >8) {
						notaCuan = "Notable";
					}else {
						if (nota > 9 && nota > 10) {
							notaCuan = "Sobresaliente";
						}
						
					}
				}
			}
		}
		System.out.println("Nombre:"+ nombre);
		System.out.println("Apellidos: " + apellidos);
		System.out.println("Ciclo formativo: " + CicloFormativo);
		System.out.println("Nota " + notaCuan);
	}

}
