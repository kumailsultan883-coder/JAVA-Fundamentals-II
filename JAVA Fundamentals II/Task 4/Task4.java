import java.util.Scanner;
	public class Task4{
		public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the no. of minutes that have passed since midnight: ");
		int N = sc.nextInt();
		
		int hours = N/60;
		int mins = N%60;
		
		System.out.println(" The time now is " + hours + ":" + mins + "am" );
		
		sc.close();

}	
	}
		