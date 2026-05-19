package app;

public class UBSITW {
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
	private static final String PROGRAM_NAME = "BSITW";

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
			showSecondYearSemesterOptions();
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

	// Show regular semester options
	private void showSemesterOptions() {
		System.out.println("""
				1. First Sem
				2. Second Sem
				""");
	}

	// Show second year semester options (includes mid-year)
	private void showSecondYearSemesterOptions() {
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
		case MID_YEAR:
			verifySemester = "Mid Year";
			showSubjects = getSecondYearMidYearSubjects();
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

	// First Year, First Semester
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
				| GEC 4         | Purposive Communication                          |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 5         | Art Appreciation                                 |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT Inst 1     | Climate Change and Disaster Risk Management      |   2     |   2     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT GE Elec 1  | Health and Wellness Science                      |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT GE Elec 2  | Foreign Language 1                               |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 111        | Introduction to Computing                        |   3     |   2     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 112        | Computer Programming 1                           |   3     |   2     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| PE 1          | Physical Activity Towards Health and Fitness I   |   2     |   2     |     0      | None           |
				|               | (Movement Enhancement)                           |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| NSTP 1        | CWTS/LTS/MS 1                                    |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   25    |   23    |     2      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	// First Year, Second Semester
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
				| GEC 1         | Understanding the Self                           |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 2         | Readings in Philippine History                   |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 3         | Mathematics in the Modern World                  |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 7         | Ethics                                           |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 121        | Computer Programming 2                           |   3     |   2     |     1      | IT 112         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 122        | Human-Computer Interaction 1                     |   3     |   2     |     1      | IT 112         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 123        | Discrete Mathematics                             |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| PE 2          | Physical Activity Towards Health and Fitness II  |   2     |   2     |     0      | PE 1           |
				|               | (Fitness Exercise)                               |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| NSTP 2        | CWTS/LTS/MS 2                                    |   3     |   3     |     0      | NSTP 1         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   26    |   24    |     2      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	// Second Year, First Semester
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
				| GEC 6         | Science, Technology and Society                  |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 8         | The Contemporary World                           |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT Inst 2     | Creative and Critical Thinking                   |   2     |   1     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT GE Elec 3  | Foreign Language 2                               |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 211        | Data Structures and Algorithms                   |   3     |   2     |     1      | IT 121         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT Elec 1     | Platform Technologies                            |   3     |   2     |     1      | IT 121         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT Elec 2     | Object-Oriented Programming                      |   3     |   2     |     1      | IT 121         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT BPO 1      | Business Communication                           |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| PE 3          | Physical Activity Towards Health and Fitness III |   2     |   2     |     0      | PE 1, PE 2     |
				|               | (Dance and Individual/Dual Sports)               |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   25    |   21    |     4      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	// Second Year, Second Semester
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
				| GEC 9         | The Life and Works of Jose Rizal                 |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 222        | Software Engineering                             |   3     |   3     |     0      | IT 211         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 223        | Web Development                                  |   3     |   2     |     1      | IT 211         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT Elec 3     | Database Management                              |   3     |   2     |     1      | IT 211         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT Elec 4     | Mobile Application Development                   |   3     |   2     |     1      | IT 211         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 224        | Computer Networks                                |   3     |   2     |     1      | IT 211         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| PE 4          | Physical Activity Towards Health and Fitness IV  |   2     |   2     |     0      | PE1, PE2, PE3  |
				|               | (Team Sports)                                    |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   20    |   16    |     4      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	// Second Year, Mid-Year
	private String getSecondYearMidYearSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Mid-Year                                                       |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 226        | Applications Development & Emerging Technologies |   3     |   2     |     1      | IT 221         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT Elec 3     | Web Systems and Technologies                     |   3     |   2     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   6     |   4     |     2      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	// Third Year, First Semester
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
				| IT 311        | Advanced Data Structures                         |   3     |   2     |     1      | IT 211         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 312        | System Analysis and Design                       |   3     |   2     |     1      | IT 211         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 313        | Software Testing and Quality Assurance           |   3     |   2     |     1      | IT 211         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 314        | Cyber Security                                   |   3     |   2     |     1      | IT 211         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT Elec 5     | Emerging Technologies                            |   3     |   2     |     1      | IT 211         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| PE 5          | Physical Activity Towards Health and Fitness V   |   2     |   2     |     0      | PE 1, PE2, PE3,|
				|               |                                                  |         |         |            | PE 4           |
				|               | (Individual/Dual Sports)                         |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   20    |   14    |     6      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	// Third Year, Second Semester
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
				| IT GE Elec 5  | Multicultural Education                          |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 321        | Information Assurance and Security 2             |   3     |   2     |     1      | IT 314         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 322        | Social and Professional Issues                   |   3     |   3     |     0      | GEC 7          |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 323        | Capstone Project and Research 1                  |   3     |   2     |     1      | IT 226, IT 314 |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT APPDEV 4   | Game Development                                 |   3     |   2     |     1      | IT APPDEV 2    |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT APPDEV 5   | Cloud Computing                                  |   3     |   2     |     1      | IT APPDEV 2,   |
				|               |                                                  |         |         |            | IT APPDEV 3    |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   18    |   14    |     4      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	// Fourth Year, First Semester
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
				| IT GE Elec 6  | Leadership and Management in the Profession      |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 411        | System Administration and Maintenance            |   3     |   2     |     1      | IT 321         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT Elec 4     | Human-Computer Interaction 2                     |   3     |   2     |     1      | IT 122         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 412        | Capstone Project and Research 2                  |   3     |   2     |     1      | IT 323         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   12    |   9     |     3      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	// Fourth Year, Second Semester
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
				| IT 421        | Internship/OJT/Practicum (486 hours)             |   9     |   9     |     0      | 4th Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   9     |   9     |     0      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                            TOTAL NUMBER OF UNITS |                     167                         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}
}