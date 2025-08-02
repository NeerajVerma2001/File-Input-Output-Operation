package input_operations;

import java.util.Scanner;

public class ScannerInput {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("------------- Enter About Youself ------------");
		System.out.println("First Name ");
		String name = sc.nextLine();

		System.out.println("Last Name");
		String lastName = sc.nextLine();

		System.out.println("Gender");
		String gender = sc.nextLine();

		System.out.println("Age ");
		int age = sc.nextInt();
		sc.nextLine();

		System.out.println("You Company Name ");
		String companyName = sc.nextLine();

		System.out.println("salary");
		long salary = sc.nextLong();

		System.out.println("=======================\n\n=========================");
		System.out.println(name + "\n" + lastName + "\n" + gender + "\n" 
		+ age + "\n" + companyName + "\n" + salary);
		
		sc.close();

	}

}
