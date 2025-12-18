package Examen;

import java.util.Scanner;

public class CalculadoraPeaje {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			String tipoVehiculo;
			String numeroDeEjesStr;
			String abono;
			Double precioBase;
			Double numeroDeEjes;
			Scanner leer = new Scanner(System.in);
			System.out.print("Introduce el tipo de vehículo (coche, moto, camión): ");
			tipoVehiculo = leer.nextLine();
			precioBase = 1.0;
			switch (tipoVehiculo.toLowerCase()) {
				case "coche":
					precioBase = 3.0;
					break;
				case "moto":
					precioBase = 2.0;
					break;
				case "camión":
					System.out.print("Introduce el número de ejes del camión: ");
					numeroDeEjesStr = leer.nextLine();
					numeroDeEjes = Double.parseDouble(numeroDeEjesStr);
					precioBase = 5 * numeroDeEjes;
					break;
			}
			System.out.print("¿Tiene abono de autopista? (SÍ/NO): ");
			abono = leer.nextLine();
			if ((abono.toLowerCase()).equals("sí")) {
				precioBase = precioBase * 0.5;
			}
			System.out.print("El precio final del peaje es: " + precioBase + " €");
		}

	}