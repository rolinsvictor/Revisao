/*Leia a idade de uma pessoa e informe se ela é maior de idade
 *  ou menor de idade.*/

package Exercicios;
import java.util.Scanner;

public class Q15 {

	public static void main(String[] args) {
	
		Scanner input = new Scanner(System.in);
		
		System.out.println("Informe a idade: ");
		int idade = input.nextInt();
		
		if(idade >= 18 ) {
			
			System.out.println("Maior de idade.");
		}
		
		else if(idade < 18 ) {
			
			System.out.println("Menor de Idade.");
		}
		
		
		input.close();

	}

}
