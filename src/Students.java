public class Students {

    private String name;
    private String surname;
    private String dateOfBirth;
    private String address;
    private String Course;
    private char Gender;
    private String StudentId;



    Students(String name, String surname, String dateOfBirth, String address, String Course, char Gender, String StudentId) {
        setName(name);
        setSurname(surname);
        setAddress(address);
        setDateOfBirth(dateOfBirth);
        setCourse(Course);
        setGender(Gender);
        setStudentId(StudentId);
    }

    public String DisplayInformation(){
        return "ID:"+getStudentId()+"\nName:"+getName()+"\nSurname:"+getSurname()+"\nAddress:"+getAddress()+"\nDate of Birth:"+getDateOfBirth()+"\nCourse:"+getCourse()+"\nGender:"+getGender()+"\n";
    }

    public String getStudentId() {
        return StudentId;
    }

    public void setStudentId(String studentId) {
        StudentId = studentId;
    }

    public String getCourse() {
        return Course;
    }

    public void setCourse(String course) {
        Course = course;
    }

    public char getGender() {
        return Gender;
    }

    public void setGender(char gender) {
        Gender = gender;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
