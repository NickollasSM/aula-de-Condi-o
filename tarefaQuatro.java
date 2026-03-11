package aulasCondições;

import java.util.Scanner;

public class tarefaQuatro {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int mes;

		System.out.println("diga o número do mês em que está: ");
		mes = ler.nextInt();

		if (mes == 1) {
			System.out.println("estamos em Janeiro");
		} else if (mes == 2) {
			System.out.println("estamo em Fevereiro");
		} else if (mes == 3) {
			System.out.println("estamos em Março");
		} else if (mes == 4) {
			System.out.println("estamos em Abril");
		} else if (mes == 5) {
			System.out.println("estamos em Maio");
		} else if (mes == 6) {
			System.out.println("estamos em Junho");
		} else if (mes == 7) {
			System.out.println("estamos em Julho");
		} else if (mes == 8) {
			System.out.println("estamos em Agosto");
		} else if (mes == 9) {
			System.out.println("estamos em Setembro");
		} else if (mes == 10) {
			System.out.println("estamos em Outubro");
		} else if (mes == 11) {
			System.out.println("estamos em Novembro");
		} else if (mes == 12) {
			System.out.println("estamos em Dezembro");
		} 
		
		else {
			System.out.println("Este mes não existe, é invalido");
			ler.close();
		}
	}

}
