package pctAtividadesMatrizes04;

import java.util.Scanner;

public class Ex04b {

	public static void main(String[] args) {
		 Scanner receba = new Scanner(System.in);
		 
		 int[][] matriz = new int[5][5];

	        for(int i = 0; i < 5; i++) {
	            for(int j = 0; j < 5; j++) {
	                System.out.print("Digite um número: ");
	                matriz[i][j] = receba.nextInt();
	            }
	        }

	        for(int i = 0; i < 5; i++) {
	            int soma = 0;

	            for(int j= 0; j < 5; j++) {
	                soma += matriz[i][j];
	            }

	            System.out.println("Soma da coluna " + (i+1) + ": " + soma);
	        }

	        receba.close();
	    }
	}
	      