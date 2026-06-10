package vetor;

import java.util.Scanner;

public class atividade1 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		String[] nomes = new String[5];
		
		System.out.println("===ENTRADA DE DADOS===");
		for (int i =0; i < nomes.length; i++) {
			System.out.println("Digite o " + (i + 1) + "º nome: ");
			nomes[i]= ler.next();
		}
		
		for (int i =0; i < nomes.length; i++) {
			System.out.println("Posição [" + i +"]:" + nomes[i]);
		}
		
		ler.close();
	}
}
