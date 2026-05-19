package app;

public class UGMIT {
	// Constants for years
	private static final int FIRST_YEAR = 1;
	private static final int SECOND_YEAR = 2;
	private static final int UNDER_BRIDGE = 3;

	// Constants for semesters
	private static final int FIRST_SEMESTER = 1;
	private static final int SECOND_SEMESTER = 2;
	private static final int MID_SEMESTER = 3;

	// Program information
	private static final String PROGRAM_NAME = "MIT";

    // Static fields
    private static String verifyYear;
    private static String verifySemester;
    private static String showSubjects;
	
	// Getters for verification strings
	public String getVerifyProgram() {
		return PROGRAM_NAME;
	}

	public String getVerifyYear() {
		return verifyYear;
	}

	public String getVerifySemester() {
		return verifySemester;
	}

	public static String getShowSubjects() {
		return showSubjects;
	}

	// Fee structure
	private static final float[] FEES = {
			185.00f,   // Tuition Fee
			2500.00f,  // Miscellaneous Fee
			2685.00f,  // Laboratory Fee
			995.00f,   // Development Fee
			995.00f,   // Library Fee
			80.00f,    // Medical Fee
			50.00f,    // Dental Fee
			130.00f,   // Registration Fee
			80.00f,    // Guidance Fee
			80.00f,    // Cultural Fee
			90.00f,    // Athletic Fee
			80.00f,    // Library Card Fee
			135.00f,   // Insurance Fee
			55.00f,    // Student Council Fee
			70.00f,    // Publication Fee
			80.00f,    // Energy Fee
			70.00f,    // Internet Fee
			560.00f,   // Computer Laboratory Fee
			160.00f,   // Other Fees
			1720.00f   // Total Fees
	};
	
	// Calculate total fees
	public float totalMoney() {
		float totalFees = 0;
		for (float fee : FEES) {
			totalFees += fee;
		}
		return totalFees;
	}
	
	// Show year options
	public void showOptionYear() {
		System.out.println("""

				1. First Year
				2. Second Year
				3. UnderBridge
				""");
	}

	// Process year selection
	public int optionYear(int year) {
		switch (year) {
		case FIRST_YEAR:
			verifyYear = "First Year";
			showSemesterOptions();
			break;
		case SECOND_YEAR:
			verifyYear = "Second Year";
			showSemesterOptions();
			break;
		case UNDER_BRIDGE:
			verifyYear = "UnderBridge";
			System.out.println("1. First Sem");
			break;
		default:
			System.out.println("Invalid year selection");
			break;
		}
		return year;
	}

	// Show semester options
	private void showSemesterOptions() {
		System.out.println("""
				1. First Sem
				2. Second Sem
				3. Mid Year
				""");
	}

	// Process semester selection
	public int optionSemester(int year, int semester) {
		switch (year) {
		case FIRST_YEAR:
			processFirstYearSemester(semester);
			break;
		case SECOND_YEAR:
			processSecondYearSemester(semester);
			break;
		case UNDER_BRIDGE:
			processUnderBridgeSemester(semester);
			break;
		default:
			System.out.println("Invalid year selection");
			break;
		}
		return semester;
	}

	// Process first year semesters
	private void processFirstYearSemester(int semester) {
		switch (semester) {
		case FIRST_SEMESTER:
			verifySemester = "First Semester";
			showSubjects = getFirstYearFirstSemSubjects();
			break;
		case SECOND_SEMESTER:
			verifySemester = "Second Semester";
			showSubjects = getFirstYearSecondSemSubjects();
			break;
		case MID_SEMESTER:
			verifySemester = "Mid Semester";
			showSubjects = getMidYearSubjects();
			break;
		default:
			System.out.println("Invalid semester selection");
			break;
		}
		System.out.println(showSubjects);
	}

	// Process second year semesters
	private void processSecondYearSemester(int semester) {
		switch (semester) {
		case FIRST_SEMESTER:
			verifySemester = "First Semester";
			showSubjects = getSecondYearFirstSemSubjects();
			break;
		case SECOND_SEMESTER:
			verifySemester = "Second Semester";
			showSubjects = getSecondYearSecondSemSubjects();
			break;
		default:
			System.out.println("Invalid semester selection");
			break;
		}
		System.out.println(showSubjects);
	}

	// Process under bridge semester
	private void processUnderBridgeSemester(int semester) {
		if (semester == FIRST_SEMESTER) {
			verifySemester = "First Semester";
			showSubjects = getUnderBridgeSubjects();
			System.out.println(showSubjects);
		} else {
			System.out.println("Invalid semester selection for UnderBridge");
		}
	}

	// First Year, First Semester Subjects
	private String getFirstYearFirstSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     First Year                                                     |
				|____________________________________________________________________________________________________________________|
				|First Semester                                                                                                      |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                  |  Units  |            Pre-requisite              |
				|_______________|__________________________________________________|_________|_______________________________________|
				|               |                                                  |         |                                       |
				|_______________|__________________________________________________|_________|_______________________________________|
				| MIT 201       | Advanced Data Structure and Algorithm Analysis   |   3     |                 None                  |
				|_______________|__________________________________________________|_________|_______________________________________|
				| MIT 202       | Data Warehousing and Data Mining                 |   3     |                None                   |
				|_______________|__________________________________________________|_________|_______________________________________|
				| MIT 203       | Advanced Database Systems                        |   3     |                None                   |
				|_______________|__________________________________________________|_________|_______________________________________|
				| MIT 204       | Advanced Systems Design and Implementation       |   3     |                None                   |
				|_______________|__________________________________________________|_________|_______________________________________|
				|               |                                      TOTAL UNITS |   12    |                                       |
				|_______________|__________________________________________________|_________|_______________________________________|
				""";
	}

	// First Year, Second Semester Subjects
	private String getFirstYearSecondSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     First Year                                                     |
				|____________________________________________________________________________________________________________________|
				|Second Semester                                                                                                     |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                   |  Units  |            Pre-requisite             |
				|_______________|___________________________________________________|_________|______________________________________|
				|               |                                                   |         |                                      |
				|_______________|___________________________________________________|_________|______________________________________|
				| MIT 211       | IT Project Management                             |   3     |                 None                 |
				|_______________|___________________________________________________|_________|______________________________________|
				| MIT 212       | Web-based Application Development and Management  |   3     |                 None                 |
				|_______________|___________________________________________________|_________|______________________________________|
				| MIT 213       | Distributed Database System                       |   3     |                 None                 |
				|_______________|___________________________________________________|_________|______________________________________|
				| MIT 214       | Security Management in Information System         |   3     |                 None                 |
				|_______________|___________________________________________________|_________|______________________________________|
				|               |                                      TOTAL UNITS  |   12    |                                      |
				|_______________|___________________________________________________|_________|______________________________________|
				""";
	}

	// Mid Year Subjects
	private String getMidYearSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Midyear                                                        |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                  |  Units  |            Pre-requisite              |
				|_______________|__________________________________________________|_________|_______________________________________|
				|               |                                                  |         |                                       |
				|_______________|__________________________________________________|_________|_______________________________________|
				| MIT 215       | Cloud Computing                                  |   3     |                None                   |
				|_______________|__________________________________________________|_________|_______________________________________|
				| MIT 216       | Applied Machine Learning                         |   3     |                MIT 202                |
				|_______________|__________________________________________________|_________|_______________________________________|
				|               |                                      TOTAL UNITS |   6     |                                       |
				|_______________|__________________________________________________|_________|_______________________________________|
				""";
	}

	// Second Year, First Semester Subjects
	private String getSecondYearFirstSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Second Year                                                    |
				|____________________________________________________________________________________________________________________|
				|First Semester                                                                                                      |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                  |  Units  |            Pre-requisite              |
				|_______________|__________________________________________________|_________|_______________________________________|
				|               |                                                  |         |                                       |
				|_______________|__________________________________________________|_________|_______________________________________|
				| MIT Inst. 1   | Climate Change and Disaster Risk Management      |   3     |                None                   |
				|_______________|__________________________________________________|_________|_______________________________________|
				| MIT 301       | Capstone in Information Technology 1             |   3     |                2nd Year Standing      |
				|_______________|__________________________________________________|_________|_______________________________________|
				|               |                                      TOTAL UNITS |   6     |                                       |
				|_______________|__________________________________________________|_________|_______________________________________|
				""";
	}

	// Second Year, Second Semester Subjects
	private String getSecondYearSecondSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Second Year                                                    |
				|____________________________________________________________________________________________________________________|
				|Second Semester                                                                                                     |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                  |  Units  |            Pre-requisite              |
				|_______________|__________________________________________________|_________|_______________________________________|
				|               |                                                  |         |                                       |
				|_______________|__________________________________________________|_________|_______________________________________|
				| MIT 302       | Capstone in Information Technology 2             |   3     |                MIT 301                |
				|_______________|__________________________________________________|_________|_______________________________________|
				|               |                                      TOTAL UNITS |   3     |                                       |
				|_______________|__________________________________________________|_________|_______________________________________|
				""";
	}

	// Under Bridge Subjects
	private String getUnderBridgeSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                              Under Bridge Program                                                  |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                  |  Units  |            Pre-requisite              |
				|_______________|__________________________________________________|_________|_______________________________________|
				|               |                                                  |         |                                       |
				|_______________|__________________________________________________|_________|_______________________________________|
				| IT 101        | Structured Programming Languages                 |   3     |                None                   |
				|_______________|__________________________________________________|_________|_______________________________________|
				| IT 102        | Database Management Systems                      |   3     |                None                   |
				|_______________|__________________________________________________|_________|_______________________________________|
				| IT 103        | Operating Systems                                |   3     |                None                   |
				|_______________|__________________________________________________|_________|_______________________________________|
				| IT 104        | Data Communications and Computer Networks        |   3     |                None                   |
				|_______________|__________________________________________________|_________|_______________________________________|
				|               |                                      TOTAL UNITS |   12    |                                       |
				|_______________|__________________________________________________|_________|_______________________________________|
				""";
	}


}