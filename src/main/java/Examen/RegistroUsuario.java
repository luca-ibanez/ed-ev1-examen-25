package Examen;

import java.util.Scanner;

public class RegistroUsuario {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner leer = new Scanner(System.in);
		String nombre;
		String login;
		String contraseña1;
		String contraseña2;
		System.out.print("Introduce tu nombre completo: ");
		nombre = leer.nextLine();
		System.out.print("Introduce tu nombre de usuario (login): ");
		login = leer.nextLine();
		System.out.print("Introduce tu contraseña: ");
		contraseña1 = leer.nextLine();
		System.out.print("Repite la contraseña: ");
		contraseña2 = leer.nextLine();
		if (contraseña1.equals(contraseña2)) {
			System.out.println("Las contraseñas coinciden. Verificando validez...");
			if (contraseña1.length() < 8) {
				System.out.print(nombre.toUpperCase() + ": La contraseña es demasiado corta (mínimo 8 caracteres).");
			} else if ((contraseña1.toLowerCase()).contains((nombre.toLowerCase()))) {
				System.out.print(nombre.toUpperCase() + ": La contraseña no puede contener el nombre de usuario.");
			} else {
				System.out.print(nombre.toUpperCase() + ": Contraseña válida. Registro completado con éxito.");
			}
		} else {
			System.out.print(nombre.toUpperCase() + ": Las contraseñas no coinciden.");
		}
	}

}
