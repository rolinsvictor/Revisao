/*Leia dois números e mostre:
soma
subtração
multiplicação
divisão*/

package Exercicios;
import java.util.Scanner;

public class Q09 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Informe o Primeiro Número: ");
		int num01 = input.nextInt();
		
		System.out.println("Informe o Segundo Número: ");
		int num02 = input.nextInt();
		
		int soma = num01 + num02;
		int sub = num01 - num02;
		int mult = num01 * num02;
		int div = num01 / num02;
		
		System.out.println("O valor da soma é de :" + soma);
		System.out.println("O valor da subtração é de :" + sub);
		System.out.println("O valor da multiplacação é de :" + mult);
		System.out.println("O valor da divisão é de :" + div);
		
		
		input.close();

	}

}
