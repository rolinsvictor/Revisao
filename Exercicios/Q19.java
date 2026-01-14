/*Leia o salário de um funcionário:
Se salário < 2000 → aumento de 15%
Caso contrário → aumento de 10%
Mostre o novo salário.*/

package Exercicios;
import java.util.Scanner;

public class Q19 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Informe o salário do Funcionário.");
		double salario = input.nextDouble();
		
		if(salario < 2000) {
			
			double aumento = salario * 0.15;
			double novo_salario = salario + aumento;
			System.out.println("O novo salário é :" + novo_salario);
			
		}
		else {
			
			double aumento = salario * 0.1;
			double novo_salario = salario + aumento;
			System.out.println("O novo salário é :" + novo_salario);
		}
		
		input.close();

	}

}
