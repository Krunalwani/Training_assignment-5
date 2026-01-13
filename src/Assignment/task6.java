package Assignment;
import java.util.Scanner;

public class task6 {

	public static void main(String[] args) {
		// Employee Performance Rating
		Scanner s1=new Scanner(System.in);
		System.out.println("enter Your Score ");
		int Score=s1.nextInt();
		
		if(Score >=75) {
			System.out.println("EXCELLENT ");
			
		}
		else if(Score <=74 && Score <=50 ) {
			System.out.println("GOOD");
			
		}
		else System.out.println("NEED IMPROVEMENT");


	}

}
