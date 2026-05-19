package pctAtividadeMatrizes06;

public class Ex06 {

	public static void main(String[] args) {
		   int[][] matriz = {
		            {15, 25},
		            {35, 45},
		            {55, 65},
		            {75, 85},
		            {95, 105}
		        };

		        int soma = 0;
		        int quantidade = 0;
		        double media;

		        for (int i = 0; i < 5; i++) {

		            	for (int j = 0; j < 2; j++) {

		            		soma += matriz[i][j];
		            		quantidade++;
		            }
		        }

		        
		        	media = (double) soma / quantidade;

		        
		        	System.out.println("A média dos elementos da matriz é: " + media);
	}

}
