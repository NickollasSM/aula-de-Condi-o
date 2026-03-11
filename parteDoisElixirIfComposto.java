package aulasCondições;

import java.util.Scanner;

public class parteDoisElixirIfComposto {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		int numero;
		
		System.out.println("diga um númeor da calsse dos inteiros: ");
		numero = ler.nextInt();
		
		if (numero > 0 ) {
			System.out.println("o número é positivo");
		}	
		else if (numero == 0) {
			System.out.println("o número é 0");
		}
		else {
			System.out.println("o número é negativo");
		}		
		ler.close();
	}

}
