package vetor;

import java.util.Scanner;

public class atividade3 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		int[] vetorA = new int[5];
		int[] vetorB = new int[5];
		int[] vetorC = new int[10];
		
	    System.out.println("=== Digite 5 valores para o vetor A ==="); 
        for (int i = 0; i < vetorA.length; i++) { 
            System.out.print("Vetor A, posição [" + i + "]: "); 
            vetorA[i] = ler.nextInt();
	}
        System.out.println("=== Digite 5 valores para o vetor B ===");
        for (int i = 0; i < vetorB.length; i++) { 
            System.out.print("Vetor B, posição [" + i + "]: "); 
            vetorB[i] = ler.nextInt();
            }
        for (int i = 0; i < vetorA.length; i++) { 
            vetorC[i] = vetorA[i]; 
            } 
        for (int i = 0; i < vetorB.length; i++) { 
            vetorC[i + 5] = vetorB[i];
        }
        ler.close();
	}
	}