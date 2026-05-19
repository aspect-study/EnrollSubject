package app;

public class UGBLIS {
    // Constants for years
    private static final int FIRST_YEAR = 1;
    private static final int SECOND_YEAR = 2;
    private static final int THIRD_YEAR = 3;
    private static final int FOURTH_YEAR = 4;
    
    // Constants for semesters
    private static final int FIRST_SEMESTER = 1;
    private static final int SECOND_SEMESTER = 2;
    
    // Program information
    private static final String PROGRAM_NAME = "BLIS";
    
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
                break;
            case SECOND_SEMESTER:
                verifySemester = "Second Semester";
                showSubjects = getFirstYearSecondSemSubjects();
                break;
            default:
                System.out.println("Invalid semester selection");
                break;
        }
        System.out.println(showSubjects);
    }
    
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
    
    private void processThirdYearSemester(int semester) {
        switch (semester) {
            case FIRST_SEMESTER:
                verifySemester = "First Semester";
                showSubjects = getThirdYearFirstSemSubjects();
                break;
            case SECOND_SEMESTER:
                verifySemester = "Second Semester";
                showSubjects = getThirdYearSecondSemSubjects();
                break;
            default:
                System.out.println("Invalid semester selection");
                break;
        }
        System.out.println(showSubjects);
    }
    
    private void processFourthYearSemester(int semester) {
        switch (semester) {
            case FIRST_SEMESTER:
                verifySemester = "First Semester";
                showSubjects = getFourthYearFirstSemSubjects();
                break;
            case SECOND_SEMESTER:
                verifySemester = "Second Semester";
                showSubjects = getFourthYearSecondSemSubjects();
                break;
            default:
                System.out.println("Invalid semester selection");
                break;
        }
        System.out.println(showSubjects);
    }
    
    // Get subjects for each year and semester (your existing subject strings)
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
            | GEC 1         | Understanding the Self                           |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | GEC 4         | Purposive Communication                          |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | GEC 7         | Ethics                                           |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | GEC 10        | Kontekstwalisadong Komunikasyon sa Filipino      |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS 111       | Introduction to Library and Information Science  |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS Elec 1    | School/Academic Librarianship                    |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS ICT 111   | Information Processing and Handling in Libraries |   3     |   2     |     1      | None           |
            |               | and Information Centers                          |         |         |            |                |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | PE 1          | Physical Education 1                             |   2     |   2     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | NSTP 1        | Civic Welfare Training Service 1, MS, LTS        |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            |               |                                      TOTAL UNITS |   26    |   25    |     1      |                |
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
            | Course No.    |                    Course Title                  |  Unit   |     No. of Units     | Pre-requisite  |
            |_______________|__________________________________________________|_________|______________________|________________|
            |               |                                                  |         | Lecture | Laboratory |                |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | GEC 2         | Reading in Philippine History                    |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | GEC 3         | Mathematics in the Modern World                  |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | GEC 11        | Filipino sa Ibat-ibang Disiplina                 |   3     |   3     |     0      | GEC 10         |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | NSTP 1        | Climate Change and Disaster Risk Management      |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS 121       | Collection Management of Information Resources   |   3     |   3     |     0      | LIS 111        |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS Elec 2    | Special/Public Librarianship                     |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS ICT 121   | Web Technologies in Libraries and Information    |   3     |   2     |     1      | LIS ICT 111    |
            |               | Centers                                          |         |         |            |                |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | PE 2          | Physical Education 2                             |   2     |   2     |     0      | PE 1           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | NSTP 2        | Civic Welfare Training Service 2, MS, LTS        |   3     |   3     |     0      | NSTP 1         |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            |               |                                      TOTAL UNITS |   26    |   25    |     1      |                |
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
            | GEC 6         | Science, Technology & Society                    |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | GEC 7         | Ethics                                           |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT 211        | Data Structures & Algorithms                     |   3     |   2     |     1      | IT 121         |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT Elec 1     | Platform Technologies                            |   3     |   2     |     1      | IT 121         |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT Elec 2     | Object-Oriented Programming                      |   3     |   2     |     1      | IT 121         |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT BPO 1      | Business Communication                           |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | PE 3          | Physical Education 3                             |   2     |   2     |     0      | PE 2           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            |               |                                      TOTAL UNITS |   20    |   17    |     3      |                |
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
            | IT INST 1     | Climate Change & Disaster Risk Management        |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT 222        | Networking 1                                     |   3     |   2     |     1      | IT Elec 1      |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT 223        | Quantitative Methods (Including Modeling)        |   3     |   3     |     0      | IT 211         |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT 224        | Integrative Programming & Technologies           |   3     |   2     |     1      | IT 211         |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT 225        | Accounting for Information Technology            |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | IT NS 1       | Cybersecurity Principles & Emerging Challenges   |   3     |   2     |     1      | IT 212, IT 222 |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | PE 4          | Physical Education 4                             |   2     |   2     |     0      | PE 3           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            |               |                                      TOTAL UNITS |   23    |   17    |     6      |                |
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
            | GEC 9         | Life and Works of Rizal                          |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS GE Elec 3 | Environmental Science                            |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS 311       | Indexing and Abstracting                         |   3     |   3     |     0      | LIS 221,       |
            |               |                                                  |         |         |            | LIS 222        |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS 312       | Introduction to Records Management & Archives    |   3     |   3     |     0      | None           |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS 313       | Library and Information Management in Academic   |   3     |   3     |     0      | LIS 221,       |
            |               | Libraries                                        |         |         |            | LIS 222        |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS ICT 311   | Systems Analysis & Design in Libraries and       |   3     |   2     |     1      | 3rd Year       |
            |               | Information Centers                              |         |         |            | Standing       |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS Elec 5    | Educational Technology                           |   3     |   3     |     0      | 3rd Year       |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS Elec 6    | Indigenous Knowledge and Multi-Culturalism       |   3     |   3     |     0      | 3rd Year       |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            |               |                                      TOTAL UNITS |   24    |   23    |     1      |                |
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
            | LIS 321       | Management of Libraries and Information Centers  |   3     |   3     |     0      | LIS 111,       |
            |               |                                                  |         |         |            | LIS 311        |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS 322       | Information Literacy                             |   3     |   3     |     0      | LIS 111,       |
            |               |                                                  |         |         |            | LIS 211,       |
            |               |                                                  |         |         |            | LIS 221,       |
            |               |                                                  |         |         |            | LIS 311        |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS 323       | Information Sources and Services in Academic     |   3     |   3     |     0      | LIS 313        |
            |               | Librarianship                                    |         |         |            |                |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | ICT 321       | Database Design for Libraries                    |   3     |   3     |     0      | LIS ICT 311    |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS ICT 322   | Introduction to Data Science                     |   3     |   2     |     1      | LIS ICT 311    |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS 323       | Seminar in Library and Information Science       |   3     |   2     |     1      | 3rd Year       |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS Elec 8    | Foreign Language                                 |   3     |   3     |     0      | 3rd Year       |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            |               |                                      TOTAL UNITS |   21    |   19    |     2      |                |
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
            | LIS 411       | Research Methods in Library and                  |   3     |   2     |     1      | LIS 111,       |
            |               | Information Science                              |         |         |            | LIS 312        |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | LIS 412       | Library Practice 1 (200 hours)                   |   3     |   9     |     0      | LIS ICT 111,   |
            |               |                                                  |         |         |            | LIS ICT 312    |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | ICT LIS 411   | Internet Technologies and Information Services   |   3     |   2     |     1      | LIS Elec 1,    |
            |               |                                                  |         |         |            | LIS Elec 7     |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | INST 2        | Course Audit 1                                   |   6     |   6     |     0      | 4th Year       |
            |               |                                                  |         |         |            | Standing       |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            |               |                                      TOTAL UNITS |   15    |   12    |     3      |                |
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
            | LIS 421       | Thesis/Research Writing                          |   3     |   2     |     1      | LIS 411        |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            | INST 3        | Course Audit 2                                   |   6     |   6     |     0      | INST 2         |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            |               |                                      TOTAL UNITS |   9     |   8     |     1      |                |
            |_______________|__________________________________________________|_________|_________|____________|________________|
            """;
    }
}