import java.util.Scanner;
	public class Task2{
		public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter the number of apples:  " );
		int apples = input.nextInt();
		
		System.out.println(" Enter the total number of students:  ");
		int students = input.nextInt();
		
		int each = apples/students;
		System.out.println("Each student will get:  " + each  +  "Apples");

		int remaining = apples % students;

		System.out.println(" The remaining apples are: " + remaining);
}
	}
		
		