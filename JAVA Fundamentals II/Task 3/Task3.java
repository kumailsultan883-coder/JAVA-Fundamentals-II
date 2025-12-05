import java.util.Scanner;
	public class Task3{
		public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter no. of students in classA:  ");
		int classA = input.nextInt();
		
		System.out.print("Enter no. of students in classB: ");
		int classB = input.nextInt();

		System.out.print("Enter no. of students in classC: ");
		int classC = input.nextInt();
		
		int desksA = (classA + 1)/2;
		int desksB = (classB + 1)/2;
		int desksC = (classC + 1)/2;
		
		int totaldesks = desksA + desksB + desksC;

		System.out.println(" The total minimum no. of desks to be purchased are :" + totaldesks );
}
	}