/*Leia duas notas, calcule a média e informe:
Aprovado (média ≥ 7)
Recuperação (média ≥ 5 e < 7)
Reprovado (média < 5)*/

package Exercicios;
import java.util.Scanner;

public class Q17 {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Informe a primeira Nota: ");
		double nota_01 = input.nextDouble();
		
		System.out.println("Informe a segunda Nota: ");
		double nota_02 = input.nextDouble();
		
		double media = (nota_01 + nota_02)/2;
		
		if(media >= 7) {
			
			System.out.println("Aprovado");
		}
		
		else if(media >= 5 && media <= 7 ) {
			
			System.out.println("recuperação");
		}
		
		else {
			System.out.println("Reprovado");
		}
		
		input.close();

	}

}
