package aulasCondições;

import java.util.Scanner;

public class tarefaDois {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int valor1;
		int valor2;
		int resultado1;
		int resultado2;
		int resultado3;
		int resultado4;
		
		
		System.out.println("digite um valor: ");
		valor1 = ler.nextInt();
		
		System.out.println("agora um outro: ");
		valor2 = ler.nextInt();
		
		//processamento
		resultado1 = valor1+valor2;
		resultado2 = valor1-valor2;
		resultado3 = valor1*valor2;
		resultado4 = valor1/valor2;
		
		System.out.println("o resultado da soma é: " + resultado1);
		System.out.println("o resultado da subtração é: " + resultado2);
		System.out.println("o resultado da multiplicação é: " + resultado3);
		System.out.println("o resultado da divisão é: " + resultado4);
	}

}
