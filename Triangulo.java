package exerciciosCondicionais;

import java.util.Scanner;

public class Triangulo {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double lado1, lado2, lado3;

		System.out.println("Digite o valor do primeiro lado e seu triângulo: ");
		lado1 = ler.nextDouble();

		System.out.println("Digite o valor do segundo lado de seu triângulo: ");
		lado2 = ler.nextDouble();

		System.out.println("Digite o valor do terceiro lado de seu triângulo: ");
		lado3 = ler.nextDouble();

		if (lado1 == lado2 && lado1 == lado3) {
			System.out.println("Seu triângulo é equilátero");
		} else if (lado1 == lado2 && lado1 != lado3 || lado1 == lado3 && lado2 != lado3
				|| lado2 == lado3 && lado1 != lado2) {
			System.out.println("Seu triângulo é isóceles");
		} else {
			System.out.println("Seu triângulo é escaleno");
		}
		ler.close();
	}

}
