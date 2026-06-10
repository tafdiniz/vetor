package vetor;

import java.util.Scanner;

public class atividade2 {
	
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		int[] valores = new int[5];
		int soma = 0;
		
		System.out.println("=== ENTRADA DE DADOS===");
		for (int i =0; i < valores.length; i++) {
			System.out.println("Digite o " + (i + 1) + "º número inteiro: ");
			valores[i] = ler.nextInt();
			
			if (soma > 30) {
				System.out.println("A soma dos valores é: " + soma);
			} else {
				System.out.println("A soma dos valores é " + soma + " (Não é maior que 30, por isso não cumpre a condição principal).");
			}
			
			ler.close();
		}
	}

}
