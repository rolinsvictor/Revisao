/*Leia um número inteiro e informe se ele é par ou ímpar.*/

package Exercicios;
import java.util.Scanner;

public class Q18 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Informe um número inteiro:");
		int num = input.nextInt();
		
		if(num % 2 == 0 ) {
			
			System.out.println("O número é par.");
		}
		else {
			
			System.out.println("O número é impar.");
		}
		
		input.close();
		
		

	}

}
