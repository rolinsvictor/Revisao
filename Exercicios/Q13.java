/*Leia dois números e informe qual é o maior.*/

package Exercicios;
import java.util.Scanner;

public class Q13 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Informe o primeiro número: ");
		int num_01 = input.nextInt();
		
		System.out.println("Informe o segundo número: ");
		int num_02 = input.nextInt();
		
		if(num_01 > num_02) {
			
			System.out.println("O maior número é :" + num_01);
		}
		
		else if(num_01 < num_02) {
			
			System.out.println("O maior número é :" + num_02);
		}
		
		else {
			
			System.out.println("Os números informados são iguais.");
			
		}
		
		
		input.close();
		

	}

}
