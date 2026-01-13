package Assignment;
import java.util.Scanner;


public class task1 {

	public static void main(String[] args) {
		Scanner s1=new Scanner(System.in);
		System.out.println("enter Your Entry time ");
		int et=s1.nextInt();
		
		if(et<=24) {
			if(et<=9)System.out.println("ALLOWED");
			else System.out.println("LATE ENTRY");
			
		}
		else System.out.println("Invalid time");
		

	}

}
