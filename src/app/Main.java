package app;

import dao.StudentDAO;
import model.Student;
import java.util.Scanner;
import util.Validation;

public class Main {

    public static void main(String[] args) {

        Scanner sc =
                new Scanner(System.in);

        StudentDAO dao =
                new StudentDAO();

        while (true) {

            System.out.println(
                    "\n===== STUDENT MANAGEMENT SYSTEM ====="
            );

            System.out.println(
                    "1. Add Student"
            );

            System.out.println(
                    "2. View Students"
            );

            System.out.println(
                    "3. Search Student"
            );

            System.out.println(
                    "4. Update Student"
            );

            System.out.println(
                    "5. Delete Student"
            );

            System.out.println(
                    "6. Exit"
            );

            System.out.print(
                    "Enter Choice : "
            );

            int choice =
                    sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print(
                            "Enter ID : "
                    );

                    int id =
                            sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                            "Enter Name : "
                    );

                    String name =
                            sc.nextLine();
                    
                    if(!Validation.isValidName(name))
                    {
                        System.out.println(
                             "Invalid Name!"
                            );
                        continue;
                    }

                    System.out.print(
                            "Enter Age : "
                    );

                    int age =
                            sc.nextInt();

                    if(!Validation.isValidAge(age))
                    {
                        System.out.println(
                            "Invalid Age!"
                        );
                        continue;
                    }

                    System.out.print(
                            "Enter Email: "
                    );
                    sc.nextLine();
                    
                    String email=sc.nextLine();

                    if(!Validation.isValidEmail(email))
                    {
                        System.out.println(
                            "Invalid Email!"
                        );
                        continue;
                    }

                    System.out.print(
                            "Enter phone number : "
                    );

                    String phone=sc.nextLine();

                    System.out.print(
                            "Enter course : "
                    );

                    String course=sc.nextLine();

                    Student s =
                            new Student(
                                    id,
                                    name,
                                    age,
                                    email,
                                    phone,
                                    course
                            );

                    if(dao.studentExists(id))
                    {
                        System.out.println(
                            "ID Already Exists!"
                        );
                        continue;
                    }

                    dao.addStudent(s);

                    break;

                case 2:

                    dao.viewStudents();

                    break;

                case 3:

                    System.out.print(
                            "Enter Student ID : "
                    );

                    int searchId =
                            sc.nextInt();

                    dao.searchStudent(
                            searchId
                    );

                    break;

                case 4:

                    System.out.print(
                            "Enter Student ID : "
                    );

                    int updateId =
                            sc.nextInt();
                    
                    if(dao.studentExists(updateId))
                    {
                        System.out.println(
                            "ID Already Exists!"
                        );
                        continue;
                    }

                    System.out.print(
                            "Enter New Age : "
                    );

                    int newAge =
                            sc.nextInt();
                    
                    if(!Validation.isValidAge(newAge))
                    {
                        System.out.println(
                            "Invalid Age!"
                        );
                        continue;
                    }

                    dao.updateStudent(
                            updateId,
                            newAge
                    );

                    break;

                case 5:

                    System.out.print(
                            "Enter Student ID : "
                    );

                    int deleteId =
                            sc.nextInt();

                    dao.deleteStudent(
                            deleteId
                    );

                    break;

                case 6:

                    System.out.println(
                            "Thank You!"
                    );

                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice!"
                    );
            }
        }
    }
}