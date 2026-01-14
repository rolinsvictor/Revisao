/*Leia três números e informe qual é o maior deles.*/

package Exercicios;
import java.util.Scanner;

public class Q20 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Informe o primeiro número: ");
		int num_01 = input.nextInt();
		
		System.out.println("Informe o segundo número: ");
		int num_02 = input.nextInt();
		
		System.out.println("Informe o terceiro número: ");
		int num_03 = input.nextInt();
		
		if(num_01 > num_02 && num_01 > num_03) {
			
			System.out.println("O maior número é o " + num_01);
		}
		
		else if(num_02 > num_01 && num_02 > num_03) {
			
			System.out.println("O maior número é o " + num_02);
		}
		else {
			System.out.println("O maior número é o " + num_03);
		}
		
		input.close();

	}

}
