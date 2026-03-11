package aulasCondições;

import java.util.Scanner;

public class tarefaCinco {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		int valor1;
		int valor2;
		
		System.out.println("digite um valor: ");
		valor1 = ler.nextInt();
		
		System.out.println("agora digite outro: ");
		valor2 = ler.nextInt();
		
		//processamento
		if (valor1 > valor2) {
			System.out.println("o valor " + valor1 + " é maior que o valor " + valor2);
		}
		else if (valor1 >= valor2) {
			System.out.println("o valor " + valor1 + " é maior ou igual ao valor " + valor2);
		}
		else if (valor1 <= valor2) {
			System.out.println("o valor " + valor1 + " é menor ou igual ao valor " + valor2);
		}
		else if (valor1 != valor2) {
			System.out.println("o valor " + valor1 + " é diferente do valor " + valor2);
		}
		else if (valor1 == valor2) {
			System.out.println("o valor " + valor1 + " é igual ao valor " + valor2);
		}
		else if (valor1 < valor2) {
			System.out.println("o valor " + valor1 + " é menor que o valor " + valor2);
		}
			
		}
	}


