/*Leia dois números inteiros e mostre ambos na tela.*/

package Exercicios;
import java.util.Scanner;

public class Q06 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Informe o Primeiro Número: ");
		int num01 = input.nextInt();
		
		System.out.println("Informe o Segundo Número: ");
		int num02 = input.nextInt();
		
		System.out.println("O primeiro número foi o : " + num01);
		System.out.println("O segundo número foi o : " + num02);
		
		input.close();
		
		

	}

}
