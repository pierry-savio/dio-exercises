package application;

import java.util.Locale;
import java.util.Scanner;

import application.exception.ParametrosInvalidosException;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner scan = new Scanner(System.in);
		
		try {
			System.out.print("Envie o número 1: ");
			int n1 = scan.nextInt();
			System.out.print("Envie o número 2: ");
			int n2 = scan.nextInt();
			System.out.println();
			contar(n1, n2);
		}
		catch(ParametrosInvalidosException e) {
			System.out.println(e.getMessage());
		}
		finally {
			scan.close();
		}
	}
	
	public static void contar(int n1, int n2) throws ParametrosInvalidosException{
		
		if (n2 > n1) {
		
			for (int i = n1; i<n2; i++) {
				System.out.println("Imprimindo o número " + i);
			}		
		}
		else {
			throw new ParametrosInvalidosException("O segundo parâmetro deve ser maior que o primeiro");
		}
	}
}
