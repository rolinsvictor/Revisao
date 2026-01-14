/*Leia um número inteiro e imprima todos os números de 1 
 * até esse número.*/

package Exercicios;
import java.util.Scanner;

public class Q22 {

	public static void main(String[] args) {
		
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Informe um número:");
		int x = input.nextInt();
		
		int contador = 0;
		
		
			while (contador < x) {
				
			contador = contador +1;
			
			System.out.println(contador);
			
			}
			
		
		
		
		input.close();
	}

}
