package exerciciosCondicionais;

import java.util.Scanner;

public class NumeroMaior {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double numero1, numero2, numero3;

		System.out.println("Digite o primeiro número: ");
		numero1 = ler.nextDouble();

		System.out.println("Digite o segundo número: ");
		numero2 = ler.nextDouble();

		System.out.println("Digite o terceiro número: ");
		numero3 = ler.nextDouble();

		if (numero1 > numero2 && numero1 > numero3) {
			System.out.println("O número maior é: " + numero1);
		} else if (numero2 > numero1 && numero2 > numero3) {
			System.out.println("O número maior é: " + numero2);
		} else if (numero3 > numero1 && numero3 > numero2) {
			System.out.println("O número maior é: " + numero3);
		} else {
			System.out.println("Os números são iguais");
		}
		ler.close();

	}

}
