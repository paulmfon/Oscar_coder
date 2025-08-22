import java.util.Scanner;
public class SquareNumbersTask4{
 public static void main(String[] args){
Scanner input = new Scanner(System.in);

	System.out.print("Enter a number to square: ");
	int number = input.nextInt();
	
       int square = number * number;
	System.out.println("Square of " + number + " is: " + square);


}
}
