package exerciciosCondicionais;

import java.util.Scanner;

public class SaqueBanco {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double saque, total;
		final double saldoTotal = 1000;
		String usuario, cpf, senha;

		System.out.println("Bem vindo ao caixa eletrônico!");
		System.out.println("Digite seu nome de usuário: ");
		usuario = ler.next();

		System.out.println("Digite seu cpf: ");
		cpf = ler.next();

		if (cpf.equals("12345678")) {
			System.out.println("Digite sua senha: ");
			senha = ler.next();
			if (senha.equals("senha")) {
				System.out.println("Bem vindo, " + usuario);
				System.out.println("Digite o valor do saque:");
				saque = ler.nextDouble();
				if (saque <= saldoTotal) {
					total = saldoTotal - saque;
					System.out.println("Saque bem sucedido!");
					System.out.println("Valor do saque: " + saque);
					System.out.println("Saldo restante: " + total);
				} else {
					System.out.println("O valor excede o limite da conta!");
				}
			} else {
				System.out.println("Senha inválida!");
			}
		} else {
			System.out.println("Cpf inválido!");
		}
		ler.close();

	}

}
