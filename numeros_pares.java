package application;

import java.util.Locale;
import java.util.Scanner;

public class numeros_pares {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int n, nPares;
		
		IO.print("Quantos números você vai digitar? ");
		n = sc.nextInt();
		
		int[] vetor = new int[n];
		
		for(int i = 0; i<n; i++) {
			IO.print("Digite um numero: ");
			vetor[i] = sc.nextInt();
			}
		
		System.out.println("NUMEROS PARES: ");
		
		nPares = 0;
	    for (int i=0; i<n; i++) {
	        if (vetor[i] % 2 == 0) {
	        	System.out.printf("%d  ", vetor[i]);
	            nPares++;
	        }
	    }
		
		 System.out.printf("\n\nQUANTIDADE DE PARES = %d\n" , nPares);
		 
		 
		sc.close();
	}

}
