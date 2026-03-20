package prueba1;

import java.util.Scanner;

public class suma {

	public static void main(String[] args) {
		int sum =0;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime un numero");
		int num1 = sc.nextInt();
		
		System.out.println("Dime un numero");
		int num2 = sc.nextInt();
		
		
		sum = num1+num2;
		
		System.out.println("la suma es "+sum);
	}

}
