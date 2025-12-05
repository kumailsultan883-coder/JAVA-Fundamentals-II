import java.util.Scanner;
	public class Task1{
		public static void main(String[] args){
		
		Scanner input = new Scanner(System.in);
		System.out.print(" Enter a two place decimal number:");
		double decimalNumber = input.nextDouble();
		
		int cents = (int)(decimalNumber * 100);
		System.out.print(" THE Total cents in this number is: " + cents);
	
		int dollars = cents/100;
		System.out.println(" Total dollars: " + dollars);
		
		int remainingCents = cents%100;
		System.out.println(" The remaining cents are: " + remainingCents);

		int quarters = remainingCents/25;
		System.out.println(" The total quarters are: " + quarters);
		
		int dimes = remainingCents/10;
		System.out.println("The total dimes are:  " + dimes);

		int nickels = remainingCents/5;
		System.out.println("The total nickels are: " + nickels);

		int pennies = remainingCents;
		System.out.println("The total pennies are:" + remainingCents );

}
	}		
		
		
