/*Leia vários números até que seja digitado um número negativo.
Mostre a média dos números positivos digitados.*/

package Exercicios;
import java.util.Scanner;

public class Q27 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		
		int numero = 0;
		int numerador = 0;
		int media = 0;
		int cont_numeros = 0;
		
		while(numero >=0) {
			
			System.out.println("Digite um número: ");
			numero = input.nextInt();
			
			numerador = numerador + numero;
			
			cont_numeros = cont_numeros + 1;
			
			media = numerador/cont_numeros;
			
			System.out.println("A média até agora foi de :" + media);
			
			
		}
		
		input.close();

	}

}
