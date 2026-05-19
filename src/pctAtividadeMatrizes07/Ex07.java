package pctAtividadeMatrizes07;

public class Ex07 {

	public static void main(String[] args) {
		int[][] matriz = {
	            {11, 24, 38},
	            {5, 18, 40},
	            {9, 7, 19},
	            {12, 12, 9},
	            {33, 45, 2},
	            {27, 67, 1}
	        };

	        int maior = matriz[0][0];
	        int menor = matriz[0][0];

	        
	        for (int i = 0; i < 6; i++) {

	            for (int j = 0; j < 3; j++) {

	                if (matriz[i][j] > maior) {

	                    maior = matriz[i][j];
	                }

	                if (matriz[i][j] < menor) {

	                    menor = matriz[i][j];
	                }
	            }
	        }

	        
	        System.out.println("Maior elemento: " + maior);
	        System.out.println("Menor elemento: " + menor);
	    
	
	}

}
