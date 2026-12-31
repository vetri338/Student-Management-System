import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManager manager = new StudentManager();
        manager.loadFromFile();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    Student student = new Student(
                        id, name, age, department, marks
                    );

                    manager.addStudent(student);
                    break;

                case 2:

                    manager.viewStudents();
                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();

                    manager.searchStudent(id);
                    break;

                case 4:

                    System.out.print("Enter Student ID to update: ");
                    id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter New Age: ");
                    age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Department: ");
                    department = sc.nextLine();

                    System.out.print("Enter New Marks: ");
                    marks = sc.nextDouble();

                    manager.updateStudent(
                        id, name, age, department, marks
                    );
                    break;

                case 5:

                    System.out.print("Enter Student ID to delete: ");
                    id = sc.nextInt();

                    manager.deleteStudent(id);
                    break;

                case 6:

                    System.out.println("Thank you for using the application!");
                    break;

                default:

                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}