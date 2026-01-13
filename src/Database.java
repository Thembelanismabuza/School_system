import java.util.*;
public class Database {

    static ArrayList<Students> StudentsMainDataBase=new ArrayList<>();
    static ArrayList<Library> LibraryMainDataBase=new ArrayList<>();
    static ArrayList<LibraryEmployees> LibraryEmployeesMainDataBase=new ArrayList<>();

    static public void DisplayStudentDatabase(){
        System.out.println("[-----Student Database-------]");
        for(Students student:StudentsMainDataBase){
            System.out.println("ID: "+student.getName()+"\nName: "+student.getName()+"\nSurname: "+student.getSurname()
            +"Gender: "+student.DisplayInformation()+"\nCourse: "+student.getCourse()+"\nDate: "+student.getDateOfBirth()+"\nAddress: "+student.getAddress());
        }
        System.out.println("[----------------------------]");
    }

    static public void DisplayDatabase(){
        for(Library library : LibraryMainDataBase){
            System.out.println("Name:"+library.getName()+"\nISBN:"+library.getISBN()+
                    "\nAuthors:"+library.getAuthors()+"\nCourse:"+library.getCourse());
        }
    }




}
