package app;

public class UBSDSA {
	// Constants for years
	private static final int FIRST_YEAR = 1;
	private static final int SECOND_YEAR = 2;
	private static final int THIRD_YEAR = 3;
	private static final int FOURTH_YEAR = 4;

	// Constants for semesters
	private static final int FIRST_SEMESTER = 1;
	private static final int SECOND_SEMESTER = 2;

	// Program information
	private static final String PROGRAM_NAME = "BSDSA";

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
			showSemesterOptions();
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

	// Add these methods to your BSDSA class

	private String getFirstYearFirstSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     First Year                                                     |
				|____________________________________________________________________________________________________________________|
				|First Semester                                                                                                      |
				|____________________________________________________________________________________________________________________|
				| Course Number |                    Course Title                  |  Units  |     No. of units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 111       | Fundamentals of Programming                      |   3     |   2     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 112       | Discrete Structures                              |   3     |   2     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 113       | Calculus 1                                       |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 1         | Understanding the Self                           |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 2         | Readings in Philippine History                   |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 3         | Mathematics in the Modern World                  |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| PE 1          | Physical Activity Towards Health and Fitness 1   |   2     |   2     |     0      | None           |
				|               | (Movement Patterns)                              |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| NSTP/ROTC 1   | National Service Training Program/Reserve        | (3)     |   3     |     0      | None           |
				|               | Officers' Training Corps 1                       |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   23    |   21    |     2      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	private String getFirstYearSecondSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     First Year                                                     |
				|____________________________________________________________________________________________________________________|
				|Second Semester                                                                                                     |
				|____________________________________________________________________________________________________________________|
				| Course Number |                    Course Title                  |  Units  |     No. of units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 121       | Intermediate Programming                         |   3     |   2     |     1      | DSA 111        |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 122       | Calculus 2                                       |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 123       | Introduction to Statistics                       |   3     |   2     |     1      | DSA 113        |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 124       | Introduction to Data Science                     |   3     |   2     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 4         | Purposive Communication                          |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 5         | Art Appreciation                                 |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| PE 2          | Physical Activity Towards Health and Fitness 2   |   2     |   2     |     0      | PE 1           |
				|               | (Exercise Program Based)                         |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| NSTP/ROTC 2   | National Service Training Program/Reserve        | (3)     |   3     |     0      | NSTP/ROTC 1    |
				|               | Officers' Training Corps 2                       |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   23    |   20    |     3      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	private String getSecondYearFirstSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Second Year                                                    |
				|____________________________________________________________________________________________________________________|
				|First Semester                                                                                                      |
				|____________________________________________________________________________________________________________________|
				| Course Number |                    Course Title                  |  Units  |     No. of units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 211       | Data Structures and Algorithms                   |   3     |   2     |     1      | DSA 112, 121   |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 212       | Linear Algebra for Data Science                  |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 213       | Computer-Aided Statistical Inference             |   3     |   2     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 214       | Programming for Data Science                     |   3     |   2     |     1      | DSA 121        |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 6         | Science, Technology, and Society                 |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 7         | Ethics                                           |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA Inst 1    | Climate Change and Disaster Risk Management      |   2     |   2     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| PE 3          | Physical Activity Towards Health and Fitness 3   |   2     |   2     |     0      | PE 2           |
				|               | (PATH-Fit)                                       |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   22    |   19    |     3      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	private String getSecondYearSecondSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Second Year                                                    |
				|____________________________________________________________________________________________________________________|
				|Second Semester                                                                                                     |
				|____________________________________________________________________________________________________________________|
				| Course Number |                    Course Title                  |  Units  |     No. of units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 221       | Information Management                           |   3     |   2     |     1      | DSA 124, 211   |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 222       | Algorithm and Complexity                         |   3     |   2     |     1      | DSA 211        |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 223       | Artificial Intelligence                          |   3     |   2     |     1      | DSA 211        |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 224       | Information Presentation and Visualization       |   3     |   2     |     1      | DSA 123, 212,  |
				|               |                                                  |         |         |            | DSA 211        |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 8         | The Contemporary World                           |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 9         | Life and Works of Rizal                          |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA Inst 2    | Entrepreneurial Management                       |   2     |   2     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| PE 4          | Physical Activity Towards Health and Fitness 4   |   2     |   2     |     0      | PE 3           |
				|               | (PATH-Fit)                                       |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   22    |   18    |     4      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	private String getThirdYearFirstSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Third Year                                                     |
				|____________________________________________________________________________________________________________________|
				|First Semester                                                                                                      |
				|____________________________________________________________________________________________________________________|
				| Course Number |                    Course Title                  |  Units  |     No. of units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 311       | Computational Statistics                         |   3     |   3     |     0      | DSA 121,213,212|
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 312       | Exploratory Data Analysis                        |   3     |   2     |     1      | DSA 123        |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 313       | Business Intelligence                            |   3     |   2     |     1      | DSA 224        |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 314       | Machine Learning & Data Mining I                 |   3     |   2     |     1      | DSA 213,223    |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 315       | Data Management and Warehousing                  |   3     |   2     |     1      | DSA 221        |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 315       | Elective 1                                       |   3     |   2     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA Inst 3    | Creative and Critical Thinking Skills            |   2     |   2     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   20    |   15    |     5      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	private String getThirdYearSecondSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Third Year                                                     |
				|____________________________________________________________________________________________________________________|
				|Second Semester                                                                                                     |
				|____________________________________________________________________________________________________________________|
				| Course Number |                    Course Title                  |  Units  |     No. of units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 321       | Principles of Big Data                           |   3     |   2     |     1      | DSA 315        |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 322       | Information Security and Data Privacy            |   3     |   2     |     1      | 3rd Year       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 323       | Special Topics in Data Science                   |   3     |   2     |     1      | 3rd Year       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 324       | Research Methods                                 |   3     |   2     |     1      | 3rd Year       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA Elec 1    | Environmental Science                            |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 325       | Elective 2                                       |   3     |   2     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   18    |   13    |     5      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	private String getFourthYearFirstSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Fourth Year                                                    |
				|____________________________________________________________________________________________________________________|
				|First Semester                                                                                                      |
				|____________________________________________________________________________________________________________________|
				| Course Number |                    Course Title                  |  Units  |     No. of units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 411       | Social Issues and Professional Practice 1        |   3     |   3     |     0      | 4th Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 412       | Capstone Project                                 |   3     |   2     |     1      | 4th Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 413       | Elective 3                                       |   3     |   2     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 414       | Elective 4                                       |   3     |   2     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA Elec 2    | Gender and Society                               |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA Elec 3    | Foreign Language                                 |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   18    |   15    |     3      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	private String getFourthYearSecondSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Fourth Year                                                    |
				|____________________________________________________________________________________________________________________|
				|Second Semester                                                                                                     |
				|____________________________________________________________________________________________________________________|
				| Course Number |                    Course Title                  |  Units  |     No. of units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| DSA 421       | On the Job Training (320 hours)                  |   6     |   6     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   6     |   6     |     0      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                              OVERALL TOTAL UNITS |  152    |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}
}