package application;

import java.util.Locale;
import java.util.Scanner;

import entities.ContaTerminal;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Número da Agência: ");
		int numero = sc.nextInt();
		System.out.print("Nome da Agência: ");
		sc.nextLine();
		String agencia = sc.nextLine();
		System.out.print("Nome do Cliente: ");
		String nomeCliente = sc.nextLine();
		System.out.print("Saldo da Conta: ");
		Double saldo = sc.nextDouble();
		System.out.println();
		System.out.println(new ContaTerminal(numero, agencia, nomeCliente, saldo));	
	
		sc.close();
	}
}
