import java.util.*;
public class Library {


    private String Name;
    private String ISBN;
    private String Authors;
    private String Course;

    Library(String Name, String ISBN, String Authors, String Course) {
        setName(Name);
        setISBN(ISBN);
        setAuthors(Authors);
        setCourse(Course);
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getAuthors() {
        return Authors;
    }

    public void setAuthors(String authors) {
        Authors = authors;
    }

    public String getCourse() {
        return Course;
    }

    public void setCourse(String course) {
        Course = course;
    }
}
