/*Leia 10 números e conte quantos são positivos e 
 * quantos são negativos.*/

package Exercicios;
import java.util.Scanner;

public class Q26 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		int cont_positivo = 0;
		int cont_negativo = 0;
		
		for(int i = 0; i <=9; i++) {
			
			System.out.println("Informe um número: ");
			int x = input.nextInt();
		
			if(x > 0 ) {
				
			cont_positivo = cont_positivo + 1;
				
			}
			
			else {
				
				cont_negativo = cont_negativo + 1;
				
			}
			
			System.out.println("A quantidade de números positivos é :" + cont_positivo);
			System.out.println("A quantidade de números negativos é :" + cont_negativo);
		}
		
		
		input.close();

	}

}
