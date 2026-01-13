import java.awt.image.DataBufferDouble;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        int id = 0;
        Scanner scanner = new Scanner(System.in);

        boolean RegistrationBool=true;
        boolean LibraryBool=true;
        boolean MainBool=true;
        boolean DatabaseBool=true;

        while(MainBool) {


            System.out.println("*****SCHOOL SYSTEM******");
            System.out.println("1.Registration\n2.Library\n3.Database\n4.Exit\n************************");

//try
            try{
            int Mainchoice = scanner.nextInt();
            scanner.nextLine();

                switch (Mainchoice) {

                    case 1:

                        while(RegistrationBool){
                            System.out.println("-1.Register a new student\n-2.Update Student's Data\n-3.Delete Student\n-4.CheckStudent\n-5.Display the Database\n-6.Exit");

                            int RegisterMainchoice = scanner.nextInt();
                            scanner.nextLine();

                            switch (RegisterMainchoice) {
                            case 1:
                                String name;
                                String surname;
                                String dateOfBirth;
                                String address;
                                String StudentID;
                                String Course;
                                char gender;

                                System.out.println("--Course Applying For:\n--1.Computer Science\n--2.Mathematics\n--3.Architecture");
                                int CourseApplyingFor = scanner.nextInt();
                                scanner.nextLine();

                                if (CourseApplyingFor == 1) {
                                    Course = "Computer Science";
                                } else if (CourseApplyingFor == 2) {
                                    Course = "Mathematics";
                                } else if (CourseApplyingFor == 3) {
                                    Course = "Architecture";
                                } else {
                                    Course = "No Course yet";
                                }

                                System.out.println("Enter the name(s) of the Student");
                                name = scanner.nextLine();

                                System.out.println("Enter the surname of the Student");
                                surname = scanner.nextLine();

                                System.out.println("Enter the Gender of th Student(M/F");
                                gender = scanner.next().charAt(0);
                                scanner.nextLine();

                                System.out.println("Enter the date of birth of the Student(dd-mm-yyyy)");
                                dateOfBirth = scanner.nextLine();

                                System.out.println("Enter the address of the Student");
                                address = scanner.nextLine();

                                StudentID = Integer.toString(id) + gender + name.charAt(0) + surname.charAt(0);
                                id++;
                                Database.StudentsMainDataBase.add(new Students(name, surname, dateOfBirth, address, Course, gender, StudentID));
                                System.out.println(Database.StudentsMainDataBase.getFirst().DisplayInformation());
                                break;

                            case 2:
                                System.out.println("Enter the Student ID");
                                String tempId;
                                tempId = scanner.nextLine();
                                for (Students student : Database.StudentsMainDataBase) {
                                    if (student.getStudentId().equals(tempId)) {
                                        int tempUpdate;
                                        System.out.println("Data To Update\n1.Name\n2.Surname\n3.Date Of Birth\n4.Address\n5.Course\n6.Gender");
                                        tempUpdate = scanner.nextInt();
                                        scanner.nextLine();

                                        switch (tempUpdate) {
                                            case 1:
                                                System.out.println("Enter the Student's Updated Name");
                                                student.setName(scanner.nextLine());
                                                break;
                                            case 2:
                                                System.out.println("Enter the Student's Updated Surname");
                                                student.setSurname(scanner.nextLine());
                                                break;
                                            case 3:
                                                System.out.println("Enter the Student's Updated Date of birth");
                                                student.setDateOfBirth(scanner.nextLine());
                                                break;
                                            case 4:
                                                System.out.println("Enter the Student's Updated Address");
                                                student.setAddress(scanner.nextLine());
                                                break;
                                            case 5:
                                                System.out.println("Enter the Student's Updated Course");
                                                student.setCourse(scanner.nextLine());
                                                break;
                                            case 6:
                                                System.out.println("Enter the Student's Updated Gender");
                                                student.setGender(scanner.next().charAt(0));
                                                break;

                                        }


                                    } else {
                                        System.out.println("Invalid option!");

                                    }
                                }
                                break;

                            case 3:
                                System.out.println("Enter the Student ID");
                                tempId = scanner.nextLine();
                                for (Students student : Database.StudentsMainDataBase) {
                                    if (student.getStudentId().equals(tempId)) {
                                        Database.StudentsMainDataBase.remove(student);
                                        break;
                                    }
                                }
                                break;

                            case 4:
                                System.out.println("Enter the Student ID");
                                tempId = scanner.nextLine();
                                for (Students student : Database.StudentsMainDataBase) {
                                    if (student.getStudentId().equals(tempId)) {
                                        System.out.print(student.DisplayInformation());
                                    }
                                }
                                break;
                            case 5:
                                for (Students student : Database.StudentsMainDataBase) {
                                    System.out.println(student.DisplayInformation());
                                }
                                break;
                            case 6:
                                RegistrationBool=false;
                                break;
                            default:
                                System.out.println("Invalid option!");
                                break;

                        }}
                        break;

                    case 2:
                        while(LibraryBool) {
                            int LibraryMainChoice;

                            System.out.println("-1.Register A Book\n-2.Check Book Information\n-3.Librarians/Employees\n-4.Borrowed Books\n-5.Exit");

                            LibraryMainChoice = scanner.nextInt();
                            scanner.nextLine();

                            switch (LibraryMainChoice) {
                                case 1:

                                    String Name;
                                    String ISBN;
                                    String Authors;
                                    String Course;

                                    System.out.println("Enter the ISBN of the Book");
                                    ISBN=scanner.nextLine();

                                    System.out.println("Enter the Name of the Book");
                                    Name=scanner.nextLine();

                                    System.out.println("Enter the Authors of the Book");
                                    Authors=scanner.nextLine();

                                    System.out.println("Enter the Course of the Book");
                                    Course=scanner.nextLine();

                                    Database.LibraryMainDataBase.add(new Library(Name, ISBN, Authors, Course));

                                    System.out.println("Library Added Successfully");
                                    break;

                                case 2:
                                    String checkISBN;
                                    System.out.println("Enter the ISBN of the Book");
                                    checkISBN=scanner.nextLine();

                                    for(Library checkBook:Database.LibraryMainDataBase){
                                        if(checkBook.getISBN().equals(checkISBN)){
                                            System.out.println("Name:"+checkBook.getName()+"\nISBN:"+checkBook.getISBN()+"\nAuthors:"+checkBook.getAuthors()+"\nCourse:"+checkBook.getCourse());
                                            break;
                                        }
                                        else{
                                            System.out.println("Book Not Found");
                                        }
                                    }
                                case 3:

                                    int EmployeeMainChoice;
                                    System.out.println("1:Display Employee Info\n2:Register Employee Information");
                                    EmployeeMainChoice = scanner.nextInt();
                                    scanner.nextLine();

                                    switch (EmployeeMainChoice){
                                        case 1:

                                            String displayEmployee;

                                            System.out.println("Enter Id of the Employee:");
                                            displayEmployee=scanner.nextLine();

                                            for (LibraryEmployees display: Database.LibraryEmployeesMainDataBase) {
                                                if(display.getID().equals(displayEmployee)){
                                                    System.out.println(display.DisplayInformation());
                                                    break;
                                                }

                                            }
                                            break;



                                        case 2:

                                            String registerName;
                                            String registerSurname;
                                            String registerID;
                                            String registerDateOfBirth;
                                            String registerAddress;
                                            String registerGender;

                                            System.out.println("Enter the Name of the Employee:");
                                            registerName=scanner.nextLine();

                                            System.out.println("Enter the Surname of the Employee:");
                                            registerSurname=scanner.nextLine();

                                            System.out.println("Enter the Gender of the Employee:");
                                            registerGender=scanner.nextLine();

                                            System.out.println("Enter the date of birth of the Employee:(dd-mm-yyyy)");
                                            registerDateOfBirth=scanner.nextLine();

                                            System.out.println("Enter the Address of the Employee:");
                                            registerAddress=scanner.nextLine();

                                            registerID=Integer.toString(LibraryEmployees.IDCreator) + registerGender.charAt(0) + registerName.charAt(0) + registerSurname.charAt(0);

                                            LibraryEmployees.IDCreator+=1;

                                            Database.LibraryEmployeesMainDataBase.add(new LibraryEmployees(registerName,registerSurname,registerID,registerDateOfBirth,registerAddress,registerGender));
                                            for (LibraryEmployees x: Database.LibraryEmployeesMainDataBase) {

                                                    System.out.print(x.DisplayInformation()+"\n\n");

                                            }
                                            break;
                                    }
                                case 4:
                                    /////////////////////////////////////
                                    ///  ////////////////////////////////EDIT/////////////
                                case 5:
                                    LibraryBool=false;
                            }

                        }
                        ;
                        break;
                    case 3:
                        while(DatabaseBool) {

                            System.out.println("1.Display Students Database\n2.Display Librarians Database\n3.Display Library Employees Database\n4.Exit");
                            int databaseChoice = scanner.nextInt();
                            scanner.nextLine();

                            switch(databaseChoice){
                                case 1:
                                    Database.DisplayStudentDatabase();
                                    break;

                            }

                        }
                        break;

                    case 4:
                        MainBool=false;
                }
            }

            catch(Exception e){
                    System.out.println("Invalid option!");
                }

            }
        }

}