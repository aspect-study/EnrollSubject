package app;

import java.util.Scanner;

public class Option {

	// Instance variables
	private static int userYear;
	private static int userSemester;
	private static int paymentOption;
	private static int paymentProcess;

	// Program verification strings
	private static String verifyProgram;
	private static String verifyYear;
	private static String verifySemester;

	private final static Scanner scanner = new Scanner(System.in);

	public static String getVerifyProgram() {
		return verifyProgram;
	}

	public static String getVerifyYear() {
		return verifyYear;
	}

	public static String getVerifySemester() {
		return verifySemester;
	}

	public static void showOptionProgramLevel() {
		System.out.println("""
				Mamili ka:
				1. Graduate
				2. Undergraduate
				""");
	}
	
	public static int programLevelOption(int userProgramLevel) {
		switch (userProgramLevel) {
		case 1:
			System.out.println("""

					1. Master in Information Technology (MIT)
					2. Bachelor of Library in Information Science (BLIS)
					""");
			break;
		case 2:
			System.out.println("""

					1. Bachelor of Science in Information Systems (BSIS) BPO Track
					2. Bachelor of Science Computer Science (BSCS) Data Mining Track
					3. Bachelor of Science Data Science Analytics (BSDSA)
					4. Bachelor of Science in Information Technology (BSIT) WMAD Track
					5. Bachelor of Science in Information Technology (BSIT) NETSEC Track
					""");
			break;
		default:
			System.out.println("Invalid Selection");
			break;
		}
		return userProgramLevel;
	}

	public static int userProgramOption(int userProgramLevel, int userProgram) {
		switch (userProgramLevel) {
		case 1: // Graduate Programs
			switch (userProgram) {
			case 1: // MIT
				processMITProgram();
				break;
			case 2: // BLIS
				processBLISProgram();
				break;
			default:
				System.out.println("Invalid Graduate Program Selection");
				break;
			}
			break;

		case 2: // Undergraduate Programs
			switch (userProgram) {
			case 1: // BSIS
				processBSISProgram();
				break;
			case 2: // BSCS
				processBSCSProgram();
				break;
			case 3: // BSDSA
				processBSDSAProgram();
				break;
			case 4: // BSIT WMAD
				processBSITWProgram();
				break;
			case 5: // BSIT NETSEC
				processBSITNProgram();
				break;
			default:
				System.out.println("Invalid Undergraduate Program Selection");
				break;
			}
			break;

		default:
			System.out.println("Invalid Program Level");
			break;
		}
		return userProgram;
	}

	// Individual program processing methods
	private static void processMITProgram() {
		try {
			UGMIT mit = new UGMIT();
			verifyProgram = mit.getVerifyProgram();
			mit.showOptionYear();
			System.out.print("Choose your year: ");
			userYear = getIntegerInput();
			mit.optionYear(userYear);
			verifyYear = mit.getVerifyYear();
			
			System.out.print("Choose your Semester: ");
			userSemester = getIntegerInput();
			mit.optionSemester(userYear, userSemester);
			verifySemester = mit.getVerifySemester();

			processPayment(mit.totalMoney());
		} catch (Exception e) {
			System.out.println("Error processing MIT program. Please try again.");
		}
	}

	private static void processBLISProgram() {
		try {
			UGBLIS blis = new UGBLIS();
			verifyProgram = blis.getVerifyProgram();
			blis.showOptionYear();
			System.out.print("Choose your year: ");
			userYear = getIntegerInput();
			blis.optionYear(userYear);
			verifyYear = blis.getVerifyYear();
			
			System.out.print("Choose your Semester: ");
			userSemester = getIntegerInput();
			blis.optionSemester(userYear, userSemester);
			
			verifySemester = blis.getVerifySemester();
			processPayment(blis.totalMoney());
		} catch (Exception e) {
			System.out.println("Error processing BLIS program. Please try again.");
		}
	}

	private static void processBSISProgram() {
		try {
			UBSIS bsis = new UBSIS();
			verifyProgram = bsis.getVerifyProgram();
			bsis.showOptionYear();
			System.out.print("Choose your year: ");
			userYear = getIntegerInput();
			bsis.optionYear(userYear);
			verifyYear = bsis.getVerifyYear();

			System.out.print("Choose your Semester: ");
			userSemester = getIntegerInput();
			bsis.optionSemester(userYear, userSemester);
			
			verifySemester = bsis.getVerifySemester();
			processPayment(bsis.totalMoney());
		} catch (Exception e) {
			System.out.println("Error processing BSIS program. Please try again.");
		}
	}

	private static void processBSCSProgram() {
		try {
			UBSCS bscs = new UBSCS();
			verifyProgram = bscs.getVerifyProgram();
			bscs.showOptionYear();
			System.out.print("Choose your year: ");
			userYear = getIntegerInput();
			bscs.optionYear(userYear);
			verifyYear = bscs.getVerifyYear();

			System.out.print("Choose your Semester: ");
			userSemester = getIntegerInput();
			bscs.optionSemester(userYear, userSemester);
			
			verifySemester = bscs.getVerifySemester();
			processPayment(bscs.totalMoney());
		} catch (Exception e) {
			System.out.println("Error processing BSCS program. Please try again.");
		}
	}

	private static void processBSDSAProgram() {
		try {
			UBSDSA bsdsa = new UBSDSA();
			verifyProgram = bsdsa.getVerifyProgram();
			bsdsa.showOptionYear();
			System.out.print("Choose your year: ");
			userYear = getIntegerInput();
			bsdsa.optionYear(userYear);
			verifyYear = bsdsa.getVerifyYear();

			System.out.print("Choose your Semester: ");
			userSemester = getIntegerInput();
			bsdsa.optionSemester(userYear, userSemester);
			
			verifySemester = bsdsa.getVerifySemester();
			processPayment(bsdsa.totalMoney());
		} catch (Exception e) {
			System.out.println("Error processing BSDSA program. Please try again.");
		}
	}

	private static void processBSITWProgram() {
		try {
			UBSITW bsitw = new UBSITW();
			verifyProgram = bsitw.getVerifyProgram();
			bsitw.showOptionYear();
			System.out.print("Choose your year: ");
			userYear = getIntegerInput();
			bsitw.optionYear(userYear);
			verifyYear = bsitw.getVerifyYear();

			System.out.print("Choose your Semester: ");
			userSemester = getIntegerInput();
			bsitw.optionSemester(userYear, userSemester);
			
			verifySemester = bsitw.getVerifySemester();
			processPayment(bsitw.totalMoney());
		} catch (Exception e) {
			System.out.println("Error processing BSIT WMAD program. Please try again.");
		}
	}

	private static void processBSITNProgram() {
		try {
			UBSITN bsitn = new UBSITN();
			verifyProgram = bsitn.getVerifyProgram();
			bsitn.showOptionYear();
			System.out.print("Choose your year: ");
			userYear = getIntegerInput();
			bsitn.optionYear(userYear);
			verifyYear = bsitn.getVerifyYear();

			System.out.print("Choose your Semester: ");
			userSemester = getIntegerInput();
			bsitn.optionSemester(userYear, userSemester);
			
			verifySemester = bsitn.getVerifySemester();
			processPayment(bsitn.totalMoney());
		} catch (Exception e) {
			System.out.println("Error processing BSIT NETSEC program. Please try again.");
		}
	}

	// Process payment
	private static void processPayment(float totalAmount) {
		Payment.getTotal(totalAmount);
		Payment.printOption();

		System.out.print("Enter your payment option: ");
		paymentOption = getIntegerInput();
		Payment.paymentOption(paymentOption);

		System.out.print("Enter your payment process: ");
		paymentProcess = getIntegerInput();
		Payment.paymentProcess(paymentOption, paymentProcess);

		Payment.paymentCashSummary();
		
		// Close the scanner after all operations are complete
        cleanup();
	}

	// Helper method for getting integer input
	private static int getIntegerInput() {
		while (true) {
			try {
				return Integer.parseInt(scanner.nextLine());
			} catch (NumberFormatException e) {
				System.out.println("Please enter a valid number.");
			}
		}
	}
	
	public static void cleanup() {
        if (scanner != null) {
            scanner.close();
        }
    }
}