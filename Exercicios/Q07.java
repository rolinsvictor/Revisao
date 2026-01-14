/*Leia o nome de uma pessoa e exiba a mensagem:
"Bem-vindo(a), <nome>!"*/

package Exercicios;
import java.util.Scanner;

public class Q07 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Informe o seu Nome: ");
		String nome = input.nextLine();
		
		System.out.println("Bem-Vindo(a)," + nome);
		
		
		input.close();

	}

}
