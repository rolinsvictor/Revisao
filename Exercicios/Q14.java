/*Leia um número e informe se ele é positivo, negativo ou zero.*/

package Exercicios;
import java.util.Scanner;

public class Q14 {

	public static void main(String[] args) {
	
		Scanner input = new Scanner(System.in);
		
		System.out.println("Informe um número: ");
		int num = input.nextInt();
		
		if(num > 0 ) {
			
			System.out.println("O número é positivo.");
		}
		
		else if(num < 0 ) {
			
			System.out.println("O número é Negativo.");
		}
		else {
			System.out.println("O número é 0.");
		}
		
		
		input.close();

	}

}
