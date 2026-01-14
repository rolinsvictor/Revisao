/*Leia três notas e calcule a média aritmética.*/

package Exercicios;
import java.util.Scanner;

public class Q11 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Informe a primeira Nota");
		double nota01 = input.nextDouble();
		
		System.out.println("Informe a segunda Nota");
		double nota02 = input.nextDouble();
		
		System.out.println("Informe a terceira Nota");
		double nota03 = input.nextDouble();
		
		double media = (nota01 + nota02 + nota03)/3;
		
		System.out.println("A média é : " + media);
		
		input.close();

	}

}
