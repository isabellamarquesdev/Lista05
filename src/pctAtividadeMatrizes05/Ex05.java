package pctAtividadeMatrizes05;

import java.util.Scanner;

public class Ex05 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);

        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9},
            {10, 11, 12}
        };

        int valor;
        boolean achou = false;

        System.out.print("Digite um número: ");
        valor = receba.nextInt();

        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 3; j++) {
                if(matriz[i][j] == valor) {
                    achou = true;
                }
            }
        }

        if(achou)
            System.out.println("O valor se encontra na matriz");
        else
            System.out.println("O valor NÃO se encontra na matriz");

        receba.close();
    }
}