/*Leia números até que o usuário digite 0.
Ao final, mostre a soma dos números digitados.*/

package Exercicios;
import java.util.Scanner;

public class Q25 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		int numero = 1;
		int contador = 0;
		
		while(numero != 0) {
		
		System.out.println("Informe um número: ");
		numero = input.nextInt();
		
		
			contador = contador + numero;
			System.out.println("A soma até agora foi de :" + contador);
			System.out.println("Caso deseje para a soma, digite 0");
		}
		
		input.close();

	}

}
