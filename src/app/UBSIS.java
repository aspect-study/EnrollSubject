package app;

public class UBSIS {
	// Constants for years
	private static final int FIRST_YEAR = 1;
	private static final int SECOND_YEAR = 2;
	private static final int THIRD_YEAR = 3;
	private static final int FOURTH_YEAR = 4;

	// Constants for semesters
	private static final int FIRST_SEMESTER = 1;
	private static final int SECOND_SEMESTER = 2;

	// Program information
	private static final String PROGRAM_NAME = "BSIS";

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

	// Subject getter methods
	private String getFirstYearFirstSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                      First Year                                                    |
				|____________________________________________________________________________________________________________________|
				|First Semester                                                                                                      |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 4         | Purposive Communication                          |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 5         | Art Appreciation                                 |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 111        | Introduction to Computing                        |   3     |   2     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 112        | Computer Programming 1                           |   3     |   2     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS GE Elec 1  | Health and Wellness Science                      |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS GE Elec 2  | Multicultural Education                          |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| PE 1          | Physical Activity Towards Health Fitness I       |   2     |   2     |            | None           |
				|               | (Movement Patterns)                              |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| NSTP 1        | CWTS/LTS/MS 1                                    |   (3)   |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   20    |   18    |     2      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	private String getFirstYearSecondSemSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                      First Year                                                    |
				|____________________________________________________________________________________________________________________|
				|Second Semester                                                                                                     |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 1         | Understanding the Self                           |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 2         | Readings in Philippine History                   |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 3         | Mathematics in the Modern World                  |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS GEC Elec 2 | Gender and Society                               |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS INST 1     | Climate Change and Disaster Risk Management      |   2     |   2     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 121        | Fundamentals of Information Systems              |   3     |   2     |     1      | IS 111         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 122        | Computer Programming 2                           |   3     |   2     |     1      | IS 112         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| PE 2          | Physical Activity Towards Health Fitness II      |   2     |   2     |            | PE 1           |
				|               | (Exercise Program)                               |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| NSTP 2        | CWTS/LTS/MS 2                                    |   (3)   |   3     |            | NSTP 1         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   22    |   21    |     1      |                |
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
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 6         | Science, Technology, and Society                 |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 8         | The Contemporary World                           |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS Inst 2     | Creative and Critical Thinking                   |   2     |   1     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 211        | Data Structures and Algorithms                   |   3     |   2     |     1      | IS 122         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 212        | Professional Issues in Information Systems       |   3     |   3     |            | IS 111, IS 121 |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 213        | IT Infrastructure and Network Technologies       |   3     |   2     |     1      | IS 111, IS 121 |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 214        | Organization and Management Concepts             |   3     |   3     |            | IS 111         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| PE 3          | Physical Activity Towards Health Fitness III     |   2     |   2     |            | PE 1, PE 2     |
				|               |(Dance, Sports, Group Exercise,                   |         |         |            |                |
				|               | Outdoor Adventure Activities)                    |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS BPO 211    | Business Communication for BPO                   |   3     |   3     |            | GEC 4          |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   25    |   22    |     3      |                |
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
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 7         | Ethics                                           |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| GEC 9         | Life and Works of Rizal                          |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS GE Elec 1  | Entrepreneurial Mind                             |   3     |   3     |            | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 221        | Systems Analysis and Design                      |   3     |   2     |     1      | 2nd Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 222        | Financial Management                             |   3     |   3     |            | IS 214         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS Elec 1     | IT Audit and Controls                            |   3     |   2     |     1      | 2nd Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| PE 4          | Physical Activity Towards Health Fitness IV      |   2     |   2     |            | PE 1, PE 2,    |
				|               | (Dance, Sports, Group Exercise,                  |         |         |            | PE 3           |
				|               | Outdoor Adventure Activities)                    |         |         |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS BPO 221    | Service Culture                                  |   3     |   3     |            | IS BPO 211     |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   23    |   20    |     3      |                |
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
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 311        | Information Management                           |   3     |   2     |     1      | IS 211         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 312        | Enterprise Architecture                          |   3     |   2     |     1      | IS 213         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 313        | Business Process Management                      |   3     |   2     |     1      | IS 222         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 314        | Quantitative Methods                             |   3     |   2     |     1      | 3rd Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS Elec 2     | Data Mining                                      |   3     |   2     |     1      | 3rd Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS BPO 311    | Fundamentals of Business Process Outsourcing 101 |   3     |   3     |            | IS BPO 211,    |
				|               |                                                  |         |         |            | IS BPO 221     |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS BPO 312    | Principles of Systems Thinking                   |   3     |   3     |            | IS BPO 211,    |
				|               |                                                  |         |         |            | IS BPO 221     |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   21    |   17    |     4      |                |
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
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 321        | IS Project Management                            |   3     |   2     |     1      | IS 221         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 322        | IS Innovation and New Technologies               |   3     |   2     |     1      | 3rd Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 323        | IS Risk Management                               |   3     |   2     |     1      | IS 313         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 324        | Capstone Project and Research 1                  |   3     |   2     |     1      | IS 311-314     |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS Elec 3     | Business Analytics                               |   3     |   2     |     1      | 3rd Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS BPO 321    | Service Management                               |   3     |   3     |            | IS BPO 311     |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS BPO 322    | Business Communication 2                         |   3     |   3     |            | IS BPO 211     |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   21    |   16    |     5      |                |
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
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 411        | IS Strategy, Management, and Acquisition         |   3     |   3     |            | 4th Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 412        | Applications Development and Emerging            |   3     |   2     |     1      | 4th Year       |
				|               | Technologies                                     |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 413        | Software Development                             |   3     |   3     |            | 4th Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 414        | Information Systems Auditing and Governance      |   3     |   3     |            | 4th Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 415        | Information Systems Quality Assurance            |   3     |   2     |     1      | 4th Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS Elec 4     | Emerging Technologies and Innovations            |   3     |   3     |            | 4th Year       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS BPO 411    | Advanced Business Process Outsourcing            |   3     |   3     |            | 4th Year       |
				|               |                                                  |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   21    |   18    |     3      |                |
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
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IS 421        | Practicum for Information Systems/Internship     |   9     |   9     |            | 4th Year       |
				|               | Program (486 hours)                              |         |         |            | Standing       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   9     |   9     |            |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                            TOTAL NUMBER OF UNITS |               156.0                             |
				|_______________|__________________________________________________|_________________________________________________|
				""";
	}
}