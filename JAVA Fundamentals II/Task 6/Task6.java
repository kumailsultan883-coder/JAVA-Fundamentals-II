import java.util.Scanner;
	public class Task6{
		public static void main(String[] args){
	        Scanner sc =  new Scanner(System.in);
		
		System.out.print("Enter the total no. of hours worked in a week:  ? ");
		double hoursworked = sc.nextDouble();

		System.out.print(" Enter the pay rate per hour in dollars:  ? ");
		double payrate = sc.nextDouble();

		double totalincome = hoursworked * 5 * payrate;
		double tax = (totalincome*14)/100;
		double netincome = totalincome-tax;
		
		double clothing = (netincome*10)/100;
		double schoolsupplies = (1*netincome)/100;
		double savings = ((25*netincome)/100);
		double additional = savings*0.50;
		

		System.out.println( "The total income before tax is: " + "$" + totalincome);
		System.out.println(" The total income after tax is: " + "$" + netincome);
		System.out.println(" The clothing expense is: " + "$" + clothing);
		System.out.println( " The Schooling supplies expense is: " + schoolsupplies);
		System.out.println( " Money saved in buying saving bonds: " + "$" + savings);
		System.out.println( " Money spend by the parents to buy additional bonds: " + "$" +additional);
		
		sc.close();

}
	}

		