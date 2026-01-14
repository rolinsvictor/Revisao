/*Imprima apenas os números pares de 1 a 20.*/

package Exercicios;

public class Q23 {

	public static void main(String[] args) {
		
		int num = 0;
		int contador = 0;
		
		while (contador <= 9) {
			
			num = num + 1;
		
			if(num  % 2 == 0 ) {
				
				System.out.println(num);
				
				contador = contador + 1;
				
			}
			
		}

	}

}
