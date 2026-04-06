
import java.util.Scanner;
public class Main {
    public static void main(String[] args)
    {
        Scanner sc =  new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true)
        {
            System.out.println("===== Student Management System");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            int choice = sc.nextInt();


            switch (choice)
            {
                case 1:
                    System.out.println("Name; ");
                    String name = sc.next();
                    System.out.println("Age: ");
                    int age = sc.nextInt();
                    System.out.println("Course");
                    String course = sc.next();

                    dao.addStudent(new Student(name,age,course));
                    break;

                case 2:
                    dao.ViewStudents();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter New Name: ");
                    String newName = sc.next();

                    System.out.print("Enter New Age: ");
                    int newAge = sc.nextInt();

                    System.out.print("Enter New Course: ");
                    String newCourse = sc.next();

                    dao.updateStudent(id, newName, newAge, newCourse);
                    break;

                case 4:
                    System.out.println("Enter ID: ");
                    int deleted = sc.nextInt();

                    dao.deleteStudent(deleted);
                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }

    }
}