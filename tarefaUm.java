package aulasCondições;

import java.util.Scanner;

public class tarefaUm {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		int nota1;
		int nota2;
		int nota3;
		int nota4;
		int notaFinal;
		
		System.out.println("Digite a primeira nota do estudante: ");
		 nota1 = ler.nextInt();
		 
		 System.out.println("Digite a segunda nota do estudante: ");
		 nota2 = ler.nextInt();
		 
		 System.out.println("Digite a terceira nota do estudante: ");
		 nota3 = ler.nextInt();
		 
		 System.out.println("Digite a quarta nota do estudante: ");
		 nota4 = ler.nextInt();
		 
		 //processamento
		 notaFinal = (nota1+nota2+nota3+nota4)/4;
		 
		 if (notaFinal > 6) {
			 System.out.println("o aluno está aprovado com a nota de: " + notaFinal);
		 }
		 else if (notaFinal == 6) {
			 System.out.println("o aluno está na média");
		 }
		 else {
			 System.out.println("o aluno está reprovado com a nota de: " + notaFinal);
		 }
		 
		 
		 
	}

}
