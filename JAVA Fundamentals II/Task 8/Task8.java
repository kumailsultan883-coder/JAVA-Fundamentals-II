import java.util.Scanner;
	public class Task8{
		public static void main(String[] args){
		Scanner input = new Scanner(System.in);

		System.out.print("Enter a number from 0 to 1000: ");
		int num = input.nextInt();

		int a = num%10;
		num = num/10;

		int b = num%10;
		num = num   /10;

		int c = num%10;
		num = num/10;

		int sum = (a + b + c);
		System.out.print("Sum: " + sum);

}
	}

		
		