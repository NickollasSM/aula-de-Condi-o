package aulasCondições;

import java.util.Scanner;

public class tarefaTres {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		int dia;
		
		System.out.println("diga o número do dia da semana: ");
		dia = ler.nextInt();
		
		if (dia == 1) {
			System.out.println("hoje é domingo");
		}
		else if (dia == 2) {
			System.out.println("hoje é segunda");
		}
		else if (dia == 3) {
			System.out.println("hoje é terça");
		}
		else if (dia == 4) {
			System.out.println("hoje é quarta");
		}
		else if (dia == 5) {
			System.out.println("hoje é quinta");
		}
		else if (dia == 6) {
			System.out.println("hoje é sexta");
		}
		else if (dia == 7) {
			System.out.println("hoje é sabado");
		}
		else {
			System.out.println("Este dia não existe, é invalido");
			 ler.close();
		}
	}

}
