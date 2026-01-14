/*Leia idade, altura e peso de uma pessoa e exiba os 
 * valores informados.*/

package Exercicios;
import java.util.Scanner;

public class Q08 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Informe a Idade: ");
		int idade = input.nextInt();
		
		System.out.println("Informe a Altura: ");
		double altura = input.nextDouble();
		
		System.out.println("Informe a Peso: ");
		double peso = input.nextDouble();
		
		System.out.println("A idade informada é de: "+ idade);
		System.out.println("A altura informada é de: "+ altura);
		System.out.println("A peso informado é de: "+ peso);
		
		input.close();

	}

}
