package Assignment;
import java.util.Scanner;

public class task7 {

	 public static void main(String[] args) {
	        Scanner s1 = new Scanner(System.in);

	        int balance = s1.nextInt();
	        int withdraw = s1.nextInt();

	        if (withdraw % 100 != 0) {
	            System.out.println("INVALID AMOUNT");
	        } else if (balance < withdraw) {
	            System.out.println("INSUFFICIENT BALANCE");
	        } else {
	            System.out.println("WITHDRAWAL SUCCESSFUL");
	        }
	    }

}
