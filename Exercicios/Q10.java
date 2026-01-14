/*Leia um número inteiro e mostre o seu dobro, triplo e metade.*/

package Exercicios;
import java.util.Scanner;

public class Q10 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Informe um número: ");
		double num = input.nextDouble();
		
		double dobro = num * 2;
		double triplo = num * 3;
		double metade = num / 2;
		
		System.out.println("O dobro é :" + dobro);
		System.out.println("O triplo é :" + triplo);
		System.out.println("A metade é :" + metade);
		
		input.close();

	}

}
