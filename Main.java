import java.util.Scanner;

public class Main {
	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		show();
	}

	public static void show() {
		String name = "";
		int age = 0;
		String address = "";
		double grade = 0.0;

		// Loop until the user decides NOT to rewrite the information
		while (true) {
			System.out.print("\nEnter your name: ");
			name = scanner.nextLine();

			System.out.print("Enter your age: ");
			age = scanner.nextInt();
			scanner.nextLine(); // clear buffer

			System.out.print("Enter your address: ");
			address = scanner.nextLine();

			System.out.print("Enter your grade: ");
			grade = scanner.nextDouble();
			scanner.nextLine(); // clear buffer

			System.out.print("Would you like to rewrite your information? (y/n): ");
			char rewrite = scanner.next().charAt(0);
			scanner.nextLine(); // clear buffer

			if (rewrite != 'y') {
				System.out.println("Displaying format options...");
				break;
			}
		}

		// Loop to display information until the user chooses to exit
		while (true) {
			System.out.println("\nSelect display format: ");
			System.out.println("1. Display Full Name");
			System.out.println("2. Display Full Name and Age");
			System.out.println("3. Display Full Name and Address");
			System.out.println("4. Display Full Name and Grade");
			System.out.println("5. Display All Details");
			System.out.println("6. Re-enter Information");
			System.out.println("7. Exit");
			System.out.print("Enter your selection: ");

			int select = scanner.nextInt();
			scanner.nextLine(); // clear buffer

			switch (select) {
			case 1:
				displayName(name);
				break;

			case 2:
				displayNameAge(name, age);
				break;

			case 3:
				displayNameAddress(name, address);
				break;

			case 4:
				displayNameGrade(name, grade);
				break;

			case 5:
				displayFullDetails(name, age, address, grade);
				break;

			case 6:
				// Re-enter information
				System.out.println("\nRe-enter your information:");

				System.out.print("Enter your name: ");
				name = scanner.nextLine();

				System.out.print("Enter your age: ");
				age = scanner.nextInt();
				scanner.nextLine();

				System.out.print("Enter your address: ");
				address = scanner.nextLine();

				System.out.print("Enter your grade: ");
				grade = scanner.nextDouble();
				scanner.nextLine();
				break;

			case 7:
				System.out.println("Exiting...");
				return;

			default:
				System.out.println("Invalid selection. Please try again!");
			}
		}
	}

	// Function to display name
	public static void displayName(String name) {
		System.out.println("\nName: " + name);
	}

	// Function to display name and age
	public static void displayNameAge(String name, int age) {
		System.out.println("\nName: " + name);
		System.out.println("Age: " + age);
	}

	// Function to display name and address
	public static void displayNameAddress(String name, String address) {
		System.out.println("\nName: " + name);
		System.out.println("Address: " + address);
	}

	// Function to display name and grade
	public static void displayNameGrade(String name, double grade) {
		System.out.println("\nName: " + name);
		System.out.println("Grade: " + grade);
	}

	// Function to display all information
	public static void displayFullDetails(String name, int age, String address, double grade) {
		System.out.println("\nName: " + name);
		System.out.println("Age: " + age);
		System.out.println("Address: " + address);
		System.out.println("Grade: " + grade);
	}
}
