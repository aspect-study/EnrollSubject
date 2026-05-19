package app;

public class UBSITN {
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
	private static final String PROGRAM_NAME = "BSITN";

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
                showThirdYearSemesterOptions(); // Show mid-year option for second year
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

	// Special semester options for second year (with mid-year)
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

	// Process second year semesters (now includes mid-year)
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
            |First Semester                                                                                                      |
            |____________________________________________________________________________________________________________________|
            | Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
            |_______________|__________________________________________________|_________|______________________|________________|
            |               |                                                  |         | Lecture | Laboratory |                |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | GEC 1         | Understanding the Self                           |   3     |   3     |            | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | GEC 4         | Purposive Communication                          |   3     |   3     |            | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | GEC 3         | Mathematics in the Modern World                  |   3     |   3     |            | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | GEC 10        | Kontekstwalisadong Komunikasyon sa Filipino      |   3     |   3     |            | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT 111        | Introduction to Computing                        |   3     |   2     |     1      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT 112        | Computer Programming 1                           |   3     |   2     |     1      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | PE 1          | Physical Education 1                             |   2     |   2     |            | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | NSTP 1        | Civic Welfare Training Service 1                 |   3     |   3     |            | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            |               |                                      TOTAL UNITS |   23    |   21    |     2      |                |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            """;
    }

    // First Year, Second Semester
    private String getFirstYearSecondSemSubjects() {
        return """
            ╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
            |                                                     First Year                                                     |
            |____________________________________________________________________________________________________________________|
            |Second Semester                                                                                                     |
            |____________________________________________________________________________________________________________________|
            | Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
            |_______________|__________________________________________________|_________|______________________|________________|
            |               |                                                  |         | Lecture | Laboratory |                |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | GEC 2         | Reading in Philippine History                    |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | GEC 8         | The Contemporary World                           |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | GEC 11        | Filipino sa Ibat-ibang Disiplina                 |   3     |   3     |     0      | GEC 10         |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT 121        | Computer Programming 2                           |   3     |   2     |     1      | IT 112         |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT 122        | Human Computer Interaction 1                     |   3     |   2     |     1      | IT 112         |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT 123        | Discrete Mathematics                             |   3     |   3     |     0      | GEC 3          |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | PE 2          | Physical Education 2                             |   2     |   2     |     0      | PE 1           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | NSTP 2        | Civic Welfare Training Service 2                 |   3     |   3     |     0      | NSTP 1         |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            |               |                                      TOTAL UNITS |   23    |   21    |     2      |                |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            """;
    }

    // Second Year, First Semester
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
            | GEC 6         | Science, Technology & Society                    |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | GEC 7         | Ethics                                           |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | GEC           | Art Appreciation                                 |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT 211        | Data Structure & Algorithms                      |   3     |   2     |     1      | IT 121         |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT Elec 1     | Platform Technologies                            |   3     |   2     |     1      | IT 121         |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT Elec 2     | Object Oriented Programming                      |   3     |   2     |     1      | IT 121         |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT BPO 1      | Business Communication                           |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | PE 3          | Physical Education 3                             |   2     |   2     |     0      | PE 2           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            |               |                                      TOTAL UNITS |   23    |   20    |     3      |                |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            """;
    }

    // Second Year, Second Semester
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
            | IT INST 1     | Climate Change and Disaster Risk Management      |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT 222        | Networking 1                                     |   3     |   2     |     1      | IT Elec 1      |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT 223        | Quantitative Methods                             |   3     |   3     |     0      | IT 211         |
            |               | (including Modeling & Simulation)                |         |         |            |                |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT 224        | Integrative Programming & Technologies           |   3     |   2     |     1      | IT 211         |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT 225        | Accounting for Information Technology            |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT NS 1       | Cybersecurity Principles and Emerging Challenges |   3     |   2     |     1      | IT 212, IT 222 |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | PE 4          | Physical Education 4                             |   2     |   2     |     0      | PE 3           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            |               |                                      TOTAL UNITS |   23    |   17    |     6      |                |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            """;
    }

	// Third Year, First Semester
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
				| IT 311        | Advanced Database Systems                        |   3     |   2     |     1      | IT 221         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 312        | Networking 2                                     |   3     |   2     |     1      | IT 222         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 313        | System Integration & Architecture                |   3     |   2     |     1      | IT 224         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 314        | Information Assurance & Security 1               |   3     |   2     |     1      | IT 224         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT NS 2       | Virtual Systems and Services                     |   3     |   2     |     1      | IT 222         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   18    |   12    |     6      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	// Third Year, Second Semester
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
				| IT 321        | Information Assurance & Security 2               |   3     |   2     |     1      | IT 314         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 322        | Systems Administration and Maintenance           |   3     |   2     |     1      | IT 313         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 323        | Capstone Project and Research 1                  |   3     |   2     |     1      | 3rd Yr Standing|
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT NS 3       | Network Security                                 |   3     |   2     |     1      | IT NS 2        |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT NS 4       | Network Administration                           |   3     |   2     |     1      | IT NS 2        |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   15    |   10    |     5      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	// Fourth Year, First Semester (completing previous method)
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
				| IT GE LEC 3   | Leadership and Management in the Profession      |   3     |   3     |     0      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 411        | System Administration & Maintenance              |   3     |   2     |     1      | IT 321         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT ELEC 4     | Human-Computer Interaction 2                     |   3     |   2     |     1      | IT 122         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 412        | Capstone Project & Research 2                    |   3     |   2     |     1      | IT 323         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT NS 5       | Introduction to Network Career Certification     |   3     |   3     |     0      | 4th Year       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   15    |   12    |     3      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	// Fourth Year, Second Semester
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
				| IT 421        | Internship/ OJT/ Practicum (486 hours)           |   9     |   9     |     0      | 4th Year       |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   9     |   9     |     0      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}

	// Mid Year (Second Year)
	private String getSecondYearMidYearSubjects() {
		return """
				╔════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗
				|                                                     Midyear                                                        |
				|____________________________________________________________________________________________________________________|
				| Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
				|_______________|__________________________________________________|_________|______________________|________________|
				|               |                                                  |         | Lecture | Laboratory |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT 226        | Applications Development  Emerging Technologies  |   3     |   2     |     1      | IT 221         |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				| IT ELEC 3     | Web Systems & Technologies                       |   3     |   2     |     1      | None           |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				|               |                                      TOTAL UNITS |   6     |   4     |     2      |                |
				|_______________|__________________________________________________|_________|_________|____________|________________|
				""";
	}
}