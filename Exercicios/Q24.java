/*Leia 5 números e mostre a soma deles.*/

package Exercicios;
import java.util.Scanner;

public class Q24 {

	public static void main(String[] args) {
		
		
		Scanner input = new Scanner(System.in);
		
		int contador = 0;
		int soma = 0;
		
		while(contador <=4) {
			
			System.out.println("Digite o número a ser somado:");
			int numero = input.nextInt();
			
			soma = soma + numero;
			
			System.out.println("A soma dos números é :" + soma);
			
			contador = contador + 1;
			
		}
		
		
		input.close();

	}

}
