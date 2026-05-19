package app;

public class UserInfo {
    // Private instance variables for encapsulation
    private String name;
    private String age;
    private String address;
    private String lrn;        // Changed to lowercase to follow Java naming conventions
    private String sex;
    private String birthday;
    private String phoneNumber; // Made more readable
    private String gwa;        // Changed to lowercase to follow Java naming conventions


	private String program;
    private String year;
    private String semester;
    private String paymentStatus = "Pending"; // Added default value
    
    // Constructor to create a new UserInfo object
    public UserInfo(String name, String age, String address, String lrn,
                   String sex, String birthday, String phoneNumber, String gwa,
                   String program, String year, String semester) {
        this.name = name;
        this.age = age;
        this.address = address;
        this.lrn = lrn;
        this.sex = sex;
        this.birthday = birthday;
        this.phoneNumber = phoneNumber;
        this.gwa = gwa;
        this.program = program;
        this.year = year;
        this.semester = semester;
    }
    
    // Method to display user information
    public void displayUserInfo() {
        String userInfoFormat = """
            \n
            Hello, %s
            Eto ang iyong impormasyon:
            
            Name: %s
            Age: %s 
            Address: %s
            LRN: %s
            Sex: %s
            Birthday: %s
            Phone Number: %s
            GWA: %s
            Program: %s
            Year: %s
            Semester: %s
            Payment Status: %s
            \n
            """;
            
        System.out.printf(userInfoFormat,
            name, name, age, address, lrn, sex, 
            birthday, phoneNumber, gwa, program,
            year, semester, paymentStatus);
    }
    
    // Getter methods
    public String getName() {
        return name;
    }
    
    public String getAge() {
        return age;
    }
    
    public String getAddress() {
        return address;
    }
    
    public String getLrn() {
        return lrn;
    }
    
    public String getSex() {
        return sex;
    }
    
    public String getBirthday() {
        return birthday;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public String getGwa() {
        return gwa;
    }
    
    public String getProgram() {
        return program;
    }
    
    public String getYear() {
        return year;
    }
    
    public String getSemester() {
        return semester;
    }
    
    public String getPaymentStatus() {
        return paymentStatus;
    }
    
    // Setter for payment status
    public void setPaymentStatus(String status) {
        this.paymentStatus = status;
    }
    
    public void setProgram(String program) {
		this.program = program;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public void setSemester(String semester) {
		this.semester = semester;
	}
	
    // Static method to create and display user info in one step
    public static void introduceUser(String name, String age, String address, 
                                   String lrn, String sex, String birthday,
                                   String phoneNumber, String gwa, String program,
                                   String year, String semester) {
        UserInfo user = new UserInfo(name, age, address, lrn, sex, birthday,
                                   phoneNumber, gwa, program, year, semester);
        user.displayUserInfo();
    }
}