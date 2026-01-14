/*Leia o valor de um produto e mostre o valor com 10% de desconto.*/

package Exercicios;
import java.util.Scanner;

public class Q12 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Informe o valor do produto: ");
		double valor = input.nextDouble();
		
		double valor_desconto = valor * 0.1;
		double valor_final = valor - valor_desconto;
		
		System.out.println("O valor com o desconto é de : " + valor_final);
		
		
		input.close();
		
		

	}

}
