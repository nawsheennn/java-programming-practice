import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner (System.in);
		System.out.println("Enter numerator of first number: ");
		int a = input.nextInt();
		System.out.println("Enter denominator of first number: ");
		int b = input.nextInt();
		Fraction f1 = new Fraction (a, b);
		
		System.out.println("Enter numerator of second number: ");
		int c = input.nextInt();
		System.out.println("Enter denominator of first number: ");
		int d = input.nextInt();
		Fraction f2 = new Fraction (c, d);
		
		System.out.println("first " +f1);
		System.out.println("second " +f2);
		
		f1.add(f2);
		System.out.println("sum of first and second " +f1);
		//System.out.println(f1.add(f2).addition);		
	}

}
