/*Leia um número inteiro e mostre esse número na tela.*/

package Exercicios;
import java.util.Scanner;

public class Q05 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Informe um número inteiro: ");
		int num = input.nextInt();
		
		System.out.println("O número dígitado é o :" + num);
		
		input.close();

	}

}
