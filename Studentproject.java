import java.util.*;
import java.io.*;

class Student {
    int id;
    String name;
    int age;
    String department;
    double mark;

    Student(int id, String name, int age, String department, double mark) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.mark = mark;
    }

    void display() {
        System.out.println(id + " | " + name + " | " + age + " | " + department + " | " + mark);
    }
}

public class Studentproject {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    // Load existing records from file
    static void loadFile() throws IOException {

        File file = new File("students.txt");

        if (file.exists()) {
            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                String[] arr = data.split(",");

                if (arr.length == 5) {
                    students.add(new Student(
                        Integer.parseInt(arr[0]),
                        arr[1],
                        Integer.parseInt(arr[2]),
                        arr[3],
                        Double.parseDouble(arr[4])
                    ));
                }
            }

            reader.close();
        }
    }

    // Save all records to file
    static void saveFile() throws IOException {

        FileWriter fw = new FileWriter("students.txt");

        for (Student s : students) {
            fw.write(s.id + "," + s.name + "," + s.age + ","
                    + s.department + "," + s.mark + "\n");
        }

        fw.close();
    }

    public static void main(String[] args) throws IOException {

        loadFile();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    boolean exists = false;

                    for (Student s : students) {
                        if (s.id == id) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("ID Already Exists!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter Department: ");
                    String dept = sc.next();

                    System.out.print("Enter Mark: ");
                    double mark = sc.nextDouble();

                    students.add(new Student(id, name, age, dept, mark));

                    saveFile();

                    System.out.println("Student Added Successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No Records Found!");
                    } else {
                        for (Student s : students) {
                            s.display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int search = sc.nextInt();

                    exists = false;

                    for (Student s : students) {
                        if (s.id == search) {
                            s.display();
                            exists = true;
                            break;
                        }
                    }

                    if (!exists) {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int update = sc.nextInt();

                    exists = false;

                    for (Student s : students) {
                        if (s.id == update) {

                            System.out.print("New Name: ");
                            s.name = sc.next();

                            System.out.print("New Age: ");
                            s.age = sc.nextInt();

                            System.out.print("New Department: ");
                            s.department = sc.next();

                            System.out.print("New Mark: ");
                            s.mark = sc.nextDouble();

                            exists = true;
                            saveFile();

                            System.out.println("Updated Successfully!");
                            break;
                        }
                    }

                    if (!exists) {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    int delete = sc.nextInt();

                    exists = false;

                    for (Student s : students) {
                        if (s.id == delete) {
                            students.remove(s);
                            exists = true;
                            saveFile();

                            System.out.println("Deleted Successfully!");
                            break;
                        }
                    }

                    if (!exists) {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}