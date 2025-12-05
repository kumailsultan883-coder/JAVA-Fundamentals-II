import java.util.Scanner;
	public class Task5{
		public static void main(String[] args){

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter total litres of milk produced this morning: ");
		double milk = sc.nextDouble();

		double eachcarton = 3.78; // one carton = 3.78 litres
		double cartonprofit = 0.27; // profit on one carton 
		double litrecost  = 0.38; // one litre milk cost price

		int cartonsrequired = (int)(milk/3.78);
		double cost = milk * 0.38;  // cost price of producing milk
		double profit = cartonsrequired  * 0.27; // profit on the total cartons of milk sold

		System.out.println("Total cartons required for the produced milk:  " + cartonsrequired);
		System.out.println("Cost price of producing milk is: " + cost + " $ ");
		System.out.println("Total profit on the milk is: " + profit + " $ ");

		sc.close();

}
	}

		