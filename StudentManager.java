import java.io.*;
import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    private final String FILE_NAME = "students.txt";

    public void addStudent(Student student) {

        if (searchStudentById(student.getId()) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        students.add(student);
        saveToFile();

        System.out.println("Student added successfully!");
    }
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students) {
            student.displayStudent();
        }
    }
    public Student searchStudentById(int id) {

        for (Student student : students) {

            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }

    public void searchStudent(int id) {

        Student student = searchStudentById(id);

        if (student != null) {
            student.displayStudent();
        } else {
            System.out.println("Student not found!");
        }
    }
    public void updateStudent(int id, String name,
                              int age, String department,
                              double marks) {

        Student student = searchStudentById(id);

        if (student != null) {

            student.setName(name);
            student.setAge(age);
            student.setDepartment(department);
            student.setMarks(marks);

            saveToFile();

            System.out.println("Student updated successfully!");

        } else {
            System.out.println("Student not found!");
        }
    }
    public void deleteStudent(int id) {

        Student student = searchStudentById(id);

        if (student != null) {

            students.remove(student);
            saveToFile();

            System.out.println("Student deleted successfully!");

        } else {
            System.out.println("Student not found!");
        }
    }
    public void saveToFile() {

        try (BufferedWriter writer =
             new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Student student : students) {

                writer.write(
                    student.getId() + "," +
                    student.getName() + "," +
                    student.getAge() + "," +
                    student.getDepartment() + "," +
                    student.getMarks()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving records: " + e.getMessage());
        }
    }
    public void loadFromFile() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
             new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 5) {

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);
                    String department = data[3];
                    double marks = Double.parseDouble(data[4]);

                    students.add(
                        new Student(id, name, age, department, marks)
                    );
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading records: " + e.getMessage());
        }
    }
}