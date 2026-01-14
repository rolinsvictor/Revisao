/*Leia dois números e informe se eles são iguais ou diferentes.*/

package Exercicios;
import java.util.Scanner;

public class Q16 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Informe o primeiro número: ");
		int num_01 = input.nextInt();
		
		System.out.println("Informe o segundo número: ");
		int num_02 = input.nextInt();
		
		if(num_01 == num_02) {
			
			System.out.println("Os números informados são iguais");
			
		}
		else {
			
			System.out.println("Os números informados são diferentes");
		}
		
		input.close();

	}

}
