package pctAtividadeMatrizes01;

import java.util.Scanner;

public class Ex01 {

	public static void main(String[] args) {
		Scanner receba = new Scanner (System.in);
		
		String [][] clientes = new String [3][4];
		
		
		for (int i = 0; i < 3; i++ ) {
			System.out.println("Digite seu nome: ");
			clientes[i][0] = receba.nextLine();
			
			System.out.println("Digite seu endereço: ");
			clientes[i][1] = receba.nextLine();
			
			System.out.println("Digite seu CPF: ");
			clientes[i][2] = receba.nextLine();
			
			System.out.println("Digite seu telefone: ");
			clientes[i][3] = receba.nextLine();
			
			
		}
		
		for (int i = 0; i < 3; i++ ) {
			System.out.println("Nome: " + clientes[i][0]);
			System.out.println("Endereço: " + clientes[i][1]);
			System.out.println("CPF: " + clientes[i][2]);
			System.out.println("Telefone: " + clientes[i][3]);
			System.out.println(" ");
		}
		receba.close();
	}

}
