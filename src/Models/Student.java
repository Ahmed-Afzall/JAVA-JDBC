package Models;

public class Student {

    private int studentId;
    private String name;
    private String gender;
    private String department;
    private int yearOfStudy;
    private String phone;
    private String email;

    // DEFAULT CONSTRUCTOR
    public Student() {

    }

    // PARAMETERIZED CONSTRUCTOR
    public Student(int studentId,
                   String name,
                   String gender,
                   String department,
                   int yearOfStudy,
                   String phone,
                   String email) {

        this.studentId = studentId;
        this.name = name;
        this.gender = gender;
        this.department = department;
        this.yearOfStudy = yearOfStudy;
        this.phone = phone;
        this.email = email;
    }

    // GETTERS
    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public String getDepartment() {
        return department;
    }

    public int getYearOfStudy() {
        return yearOfStudy;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    // SETTERS
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}