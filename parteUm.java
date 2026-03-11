package aulasCondições;

import java.util.Scanner;

public class parteUm {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		int numero;
		
		System.out.println("informe um numero qualquer: ");
		numero = ler.nextInt();
		
		if (numero > 10) {
			System.out.println("o numero é maior que 10");
		}
		else {
			System.out.println("o numero é menor que 10");
		ler.close();
		}
	}

}
