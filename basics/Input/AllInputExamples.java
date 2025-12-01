import java.lang.*;
import java.util.*;

public class AllInputExamples
{
	public static void main(String[] args)
	{

		Scanner sc = new Scanner(System.in);
		

		System.out.println("Enter your full name:");
		String fullName = sc.nextLine();   //Reads full line including spaces
		

		System.out.println("Enter your age:");
		int age = sc.nextInt(); 
		

		System.out.println("Enter your height (in cm):");
		double height = sc.nextDouble();
		

		System.out.println("Enter a character:");
		char letter = sc.next().charAt(0);
		

		System.out.println("Enter two numbers:");
		int num1 = sc.nextInt();           
		int num2 = sc.nextInt();          
		

		System.out.println("\n--------- OUTPUT ---------");
		System.out.println("Full Name: " + fullName);
		System.out.println("Age: " + age);
		System.out.println("Height: " + height);
		System.out.println("Character: " + letter);
		System.out.println("Number 1: " + num1);
		System.out.println("Number 2: " + num2);
		

		sc.close();
	}
}
