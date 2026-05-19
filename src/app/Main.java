package app;

import java.util.Scanner;

public class Main {

	// Made scanner private to enforce better encapsulation
	private static final Scanner scanner = new Scanner(System.in);

	// Create a UserInfo object
	private static UserInfo currentUser;

	// Organized user information fields as constants
	private static final String[] USER_PROMPTS = {
			"Enter your first name: ",
			"Enter your age: ",
			"Enter your Address: ",
			"Enter your LRN: ",
			"Enter your Sex: ",
			"Enter your Birthday: ",
			"Enter your Phone Number: ",
			"Enter your GWA: "
	};

	// Store user responses
	private static String[] userResponses = new String[USER_PROMPTS.length];

	public static void main(String[] args) {
		collectUserInformation();
		
		// Create and set the UserInfo object
        currentUser = createUserInfo();
        
		// Pass the UserInfo object to the Payment class
        Payment.setCurrentUser(currentUser);
		showRegistrationSuccess();
		processProgramSelection();
		
        displayUserSummary();
        
		scanner.close(); // Close the scanner
	}

	// Break down the main logic into smaller, focused methods
	private static void collectUserInformation() {
		for (int i = 0; i < USER_PROMPTS.length; i++) {
			print(USER_PROMPTS[i]);
			userResponses[i] = scanner.nextLine();
		}
	}

	private static void showRegistrationSuccess() {
		println("\nRegistration Successful! Please choose your Program Level.\n");
	}

	private static void processProgramSelection() {
		// Program Level Selection
		Option.showOptionProgramLevel();
		print("Choose your program level: ");
		int programLevel = getValidIntInput();

		// Program Selection
		Option.programLevelOption(programLevel);
		print("Choose your program: ");
		int userProgram = getValidIntInput();

		// Process user's program choice
		Option.userProgramOption(programLevel, userProgram);
	}
	
	// Create a UserInfo object from user responses
    private static UserInfo createUserInfo() {
        return new UserInfo(
            userResponses[0],  // First Name
            userResponses[1],  // Age
            userResponses[2],  // Address
            userResponses[3],  // LRN
            userResponses[4],  // Sex
            userResponses[5],  // Birthday
            userResponses[6],  // Phone Number
            userResponses[7],  // GWA
            Option.getVerifyProgram(),
            Option.getVerifyYear(),
            Option.getVerifySemester()
        );
    }

	private static void displayUserSummary() {
		UserInfo.introduceUser(
				userResponses[0],  // First Name
				userResponses[1],  // Age
				userResponses[2],  // Address
				userResponses[3],  // LRN
				userResponses[4],  // Sex
				userResponses[5],  // Birthday
				userResponses[6],  // Phone Number
				userResponses[7],  // GWA
				Option.getVerifyProgram(),
				Option.getVerifyYear(),
				Option.getVerifySemester()
				);
	}

	// Helper method to handle integer input with basic error handling
	private static int getValidIntInput() {
		while (true) {
			try {
				int input = scanner.nextInt();
				scanner.nextLine(); // Clear the buffer
				return input;
			} catch (Exception e) {
				println("Please enter a valid number.");
				scanner.nextLine(); // Clear the invalid input
			}
		}
	}

	// Utility methods for output
	private static void println(String message) {
		System.out.println(message);
	}

	private static void print(String message) {
		System.out.print(message);
	}
}