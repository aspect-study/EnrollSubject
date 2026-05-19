package app;

public class UBSCS {
	// Constants for years
	private static final int FIRST_YEAR = 1;
	private static final int SECOND_YEAR = 2;
	private static final int THIRD_YEAR = 3;
	private static final int FOURTH_YEAR = 4;

	// Constants for semesters
	private static final int FIRST_SEMESTER = 1;
	private static final int SECOND_SEMESTER = 2;
	private static final int MID_YEAR = 3;

	// Program information
	private static final String PROGRAM_NAME = "BSCS";

	// Static fields
	private static String verifyYear;
	private static String verifySemester;
	private static String showSubjects;

	// Getter methods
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

				1. First year
				2. Second year
				3. Third year
				4. Fourth year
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
		case THIRD_YEAR:
			verifyYear = "Third Year";
			showThirdYearSemesterOptions(); // Special case for third year
			break;
		case FOURTH_YEAR:
			verifyYear = "Fourth Year";
			showSemesterOptions();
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
				""");
	}

	// Special semester options for third year
	private void showThirdYearSemesterOptions() {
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
		case THIRD_YEAR:
			processThirdYearSemester(semester);
			break;
		case FOURTH_YEAR:
			processFourthYearSemester(semester);
			break;
		default:
			System.out.println("Invalid year selection");
			break;
		}
		return semester;
	}

	// Process different year semesters
	private void processFirstYearSemester(int semester) {
		switch (semester) {
		case FIRST_SEMESTER:
			verifySemester = "First Semester";
			showSubjects = getFirstYearFirstSemSubjects();
			System.out.println(showSubjects);
			break;
		case SECOND_SEMESTER:
			verifySemester = "Second Semester";
			showSubjects = getFirstYearSecondSemSubjects();
			System.out.println(showSubjects);
			break;
		default:
			System.out.println("Invalid semester selection");
			break;
		}
	}

	private void processSecondYearSemester(int semester) {
		switch (semester) {
		case FIRST_SEMESTER:
			verifySemester = "First Semester";
			showSubjects = getSecondYearFirstSemSubjects();
			System.out.println(showSubjects);
			break;
		case SECOND_SEMESTER:
			verifySemester = "Second Semester";
			showSubjects = getSecondYearSecondSemSubjects();
			System.out.println(showSubjects);
			break;
		default:
			System.out.println("Invalid semester selection");
			break;
		}
	}

	private void processThirdYearSemester(int semester) {
		switch (semester) {
		case FIRST_SEMESTER:
			verifySemester = "First Semester";
			showSubjects = getThirdYearFirstSemSubjects();
			System.out.println(showSubjects);
			break;
		case SECOND_SEMESTER:
			verifySemester = "Second Semester";
			showSubjects = getThirdYearSecondSemSubjects();
			System.out.println(showSubjects);
			break;
		case MID_YEAR:
			verifySemester = "Mid Year";
			showSubjects = getThirdYearMidYearSubjects();
			System.out.println(showSubjects);
			break;
		default:
			System.out.println("Invalid semester selection");
			break;
		}
	}

	private void processFourthYearSemester(int semester) {
		switch (semester) {
		case FIRST_SEMESTER:
			verifySemester = "First Semester";
			showSubjects = getFourthYearFirstSemSubjects();
			System.out.println(showSubjects);
			break;
		case SECOND_SEMESTER:
			verifySemester = "Second Semester";
			showSubjects = getFourthYearSecondSemSubjects();
			System.out.println(showSubjects);
			break;
		default:
			System.out.println("Invalid semester selection");
			break;
		}
	}

	// Subject getter methods
	private String getFirstYearFirstSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     First Year                                                     |
				|____________________________________________________________________________________________________________________|
				|1st Semester                                                                                                        |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS Inst 1     | Climate Change and Disaster Risk Management      |   2     |   2     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 3         | Mathematics in the Modern World                  |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 4         | Purposive Communication                          |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GE Elec CS 1  | Health and Wellness Science                      |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GE Elec CS 2  | Gender and Society                               |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 111        | Introduction to Computing                        |   3     |   2     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 112        | Fundamentals of Programming                      |   3     |   2     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| PE 1          | Physical Activity Towards Health Fitness I       |   2     |   2     |            | None           |
				|               | (Movement Enhancement)                           |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| NSTP 1        | CWTS/LTS/MS 1                                    |   (3)   |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   25    |   23    |     2      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	// Add these methods to your BSCS class

	private String getFirstYearSecondSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     First Year                                                     |
				|____________________________________________________________________________________________________________________|
				|2nd Semester                                                                                                        |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 1         | Understanding the Self                           |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 2         | Readings in Philippine History                   |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 5         | Art Appreciation                                 |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GE Elec CS 3  | Foreign Language 1                               |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 121        | Discrete Structures 1                            |   3     |   2     |     1      | GEC 3          |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 122        | Intermediate Programming                         |   3     |   2     |     1      | CS 112         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| PE 2          | Physical Activity Towards Health Fitness II      |   2     |   2     |            | PE 1           |
				|               | (Fitness Exercise)                               |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| NSTP 2        | CWTS/LTS/MS 2                                    |   (3)   |   3     |            | NSTP 1         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   23    |   21    |     2      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	private String getSecondYearFirstSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Second Year                                                    |
				|____________________________________________________________________________________________________________________|
				|1st Semester                                                                                                        |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS Inst 3     | 1 hour lecture; 3 hours lab 2 units              |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 6         | Science, Technology and Society                  |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 8         | The Contemporary World                           |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS Inst 2     | Creative and Critical Thinking                   |   2     |   1     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 211        | Discrete Structures 2                            |   3     |   3     |            | CS 121         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 212        | Object-Oriented Programming                      |   3     |   2     |     1      | CS 122         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 213        | Data Structures and Algorithms                   |   3     |   2     |     1      | CS 122         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 214        | Calculus with Analytic Geometry                  |   3     |   3     |            | 2nd Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS Elec 1     | CS Elective 1                                    |   3     |   2     |     1      | 2nd Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| PE 3          | Physical Activity Towards Health Fitness III     |   2     |   2     |            | PE 1, PE 2     |
				|               | (Dance & Indiv/Dual Sports)                      |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   25    |   23    |     2      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	private String getSecondYearSecondSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Second Year                                                    |
				|____________________________________________________________________________________________________________________|
				|2nd Semester                                                                                                        |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 7         | Ethics                                           |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 9         | Life and Works of Rizal                          |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS GE Elec 1  | The Entrepreneurial Mind                         |   3     |   3     |            | CS Inst 2      |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS GE Elec 4  | Technical Writing                                |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 221        | Algorithms and Complexity                        |   3     |   3     |            | CS 213, CS 211 |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 222        | Information Management                           |   3     |   2     |     1      | CS 122         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS DM 1       | Statistical Methods for Data Analysis            |   3     |   2     |     1      | 2nd Year       |
				|               | and Inference                                    |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS DM 2       | Data Preparation and Analysis                    |   3     |   2     |     1      | 2nd Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| PE 4          | Physical Activity Towards Health Fitness IV      |   2     |   2     |            | PE 1, PE 2,    |
				|               | (Team Sports/Outdoor&Adventure Activities/Dance) |         |         |            | PE 3           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   26    |   23    |     3      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	private String getThirdYearFirstSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Third Year                                                     |
				|____________________________________________________________________________________________________________________|
				|1st Semester                                                                                                        |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 311        | Automata Theory and Formal Languages             |   3     |   3     |            | CS 221         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 312        | Architecture and Organization                    |   3     |   3     |            | CS 213, CS 121 |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 313        | Information Assurance and Security               |   3     |   2     |     1      | CS 222         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 314        | Software Engineering 1                           |   3     |   2     |     1      | CS 222, CS 212 |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 315        | Social and Professional Issues                   |   3     |   2     |     1      | Co-requisite   |
				|               |                                                  |         |         |            | with CS 314    |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS DM 3       | Data Mining Techniques and Tools                 |   3     |   2     |     1      | 3rd Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS DM 4       | Data Mining Applications                         |   3     |   2     |     1      | 3rd Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   20    |   18    |     2      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	private String getThirdYearSecondSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Third Year                                                     |
				|____________________________________________________________________________________________________________________|
				|2nd Semester                                                                                                        |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 321        | CS Thesis Writing 1                              |   3     |   2     |     1      | CS 313, CS GE  |
				|               |                                                  |         |         |            | Elec 4         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 322        | Software Engineering 2                           |   3     |   2     |     1      | CS 314         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 323        | Application Development and Emerging Technologies|   3     |   2     |     1      | CS 222         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 324        | Programming Languages                            |   3     |   2     |     1      | CS 213         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS Elec 2     | CS Elective 2                                    |   3     |   2     |     1      | 3rd Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS DM 5       | Algorithms for Data Mining                       |   3     |   2     |     1      | CS DM 3 & 4    |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS DM 6       | Data Mining Methodology                          |   3     |   2     |     1      | CS DM 3 & 4    |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   21    |   16    |     5      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	private String getThirdYearMidYearSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Midyear                                                        |
				|____________________________________________________________________________________________________________________|
				|                                                                                                                    |
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS Elec 3     | CS Elective 3                                    |   3     |   2     |     1      | 4th Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS GE Elec 2  | Multi-cultural Education                         |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS GE Elec 3  | Leadership and Management in the Profession      |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   9     |   8     |     1      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	private String getFourthYearFirstSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Fourth Year                                                    |
				|____________________________________________________________________________________________________________________|
				|1st Semester                                                                                                        |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 412        | Human-Computer Interaction                       |   1     |   1     |            | CS 122         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 413        | Networks and Communications                      |   3     |   2     |     1      | CS 213         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 414        | Operating Systems                                |   3     |   2     |     1      | CS 213         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 411        | CS Thesis Writing 2                              |   3     |   2     |     1      | CS 321         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   10    |   7     |     3      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	private String getFourthYearSecondSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Fourth Year                                                    |
				|____________________________________________________________________________________________________________________|
				|2nd Semester                                                                                                        |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| CS 421        | Practicum (486 hours)                            |   9     |   9     |            | 4th Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   9     |   9     |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                            TOTAL NUMBER OF UNITS |         |         |    168     |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}
}