package pctAtividadesMatrizes04;

import java.util.Scanner;

public class Ex04 {

	public static void main(String[] args) {
		 Scanner receba = new Scanner(System.in);

	        int[][] matriz = new int[5][5];
	        int soma = 0;

	        for(int i = 0; i < 5; i++) {
	            for(int j = 0; j < 5; j++) {
	              
	            	System.out.print("Digite um número: ");
	                matriz[i][j] = receba.nextInt();

	                if(matriz[i][j] % 2 != 0) {
	                    soma += matriz[i][j];
	                }
	            }
	        }

	        System.out.println("Os números impares somados são: " + soma);

	        receba.close();
	}
	

}
