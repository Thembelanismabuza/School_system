public class LibraryEmployees {

    static int IDCreator=0;
    private String Name;
    private String Surname;
    private String ID;
    private String DateOfBirth;
    private String Address;
    private String Gender;


    LibraryEmployees(String Name, String Surname, String ID, String DateOfBirth, String Address,String Gender) {
        setName(Name);
        setSurname(Surname);
        setID(ID);
        setDateOfBirth(DateOfBirth);
        setAddress(Address);
        setGender(Gender);

    }

    public String getGender() {
        return Gender;
    }

    public void setGender(String gender) {
        Gender = gender;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public String getSurname() {
        return Surname;
    }

    public void setSurname(String surname) {
        Surname = surname;
    }

    public String getDateOfBirth() {
        return DateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        DateOfBirth = dateOfBirth;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String  DisplayInformation(){
        return "ID:"+getID()+"\nName: "+getName()+"\nSurname: "+getSurname()+"\nDate of Birth: "+getDateOfBirth()+"\nAddress: "+getAddress()+"\nGender: "+getGender();
    }

}
