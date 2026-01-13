package Assignment;
import java.util.Scanner;

public class task2 {

	public static void main(String[] args) {
		// Number Sign Checker

		
		Scanner s1=new Scanner(System.in);
		System.out.println("enter number ");
		int n=s1.nextInt();
		if (n<0) {
			System.out.println("Negative ");
		}
		else if (n>0) {
			System.out.println("Positive ");
			
		}
		else System.out.println("Zero ");

	}

}
