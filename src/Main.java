import java.util.*;
interface DatabaseOperations {
    void addStudent();
    void viewStudents();
    void updateStudent();
    void deleteStudent();
}
class Person {
    protected String name;
    protected int age;

    void setData(String name) {
        this.name = name;
    }

    void setData(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Student extends Person {
    private int id;
    private String course;
    private int marks;

    public int getId() { return id; }
    public String getCourse() { return course; }
    public int getMarks() { return marks; }

    public void setId(int id) { this.id = id; }
    public void setCourse(String course) { this.course = course; }
    public void setMarks(int marks) { this.marks = marks; }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Age: " + age +
                ", Course: " + course +
                ", Marks: " + marks;
    }
}

class Teacher extends Person {
    private String subject;

    void setSubject(String subject) {
        this.subject = subject;
    }
}

class StudentDatabase implements DatabaseOperations {

    Scanner sc = new Scanner(System.in);
    ArrayList<Student> list = new ArrayList<>();

    public void addStudent() {
        Student s = new Student();

        System.out.print("Enter ID: ");
        s.setId(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        s.setData(name, age);

        System.out.print("Enter Course: ");
        s.setCourse(sc.nextLine());

        System.out.print("Enter Marks: ");
        s.setMarks(sc.nextInt());

        list.add(s);
        System.out.println("Student Added Successfully!\n");
    }

    public void viewStudents() {
        if (list.isEmpty()) {
            System.out.println("No Records Found.\n");
            return;
        }

        System.out.println("\n--- Student Records ---");
        for (Student s : list) {
            System.out.println(s);
        }
        System.out.println();
    }

    public void updateStudent() {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student s : list) {
            if (s.getId() == id) {

                System.out.print("New Name: ");
                String newName = sc.nextLine();

                System.out.print("New Age: ");
                int newAge = sc.nextInt();
                sc.nextLine();

                s.setData(newName, newAge);

                System.out.print("New Course: ");
                s.setCourse(sc.nextLine());

                System.out.print("New Marks: ");
                s.setMarks(sc.nextInt());

                System.out.println("Record Updated Successfully!\n");
                return;
            }
        }
        System.out.println("Student Not Found.\n");
    }

    public void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        Iterator<Student> itr = list.iterator();
        while (itr.hasNext()) {
            Student s = itr.next();
            if (s.getId() == id) {
                itr.remove();
                System.out.println("Record Deleted Successfully!\n");
                return;
            }
        }
        System.out.println("Student Not Found.\n");
    }
}

public class Main {
    public static void main(String[] args) {

        StudentDatabase db = new StudentDatabase();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("------ Student Database Menu ------");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: db.addStudent(); break;
                case 2: db.viewStudents(); break;
                case 3: db.updateStudent(); break;
                case 4: db.deleteStudent(); break;
                case 5: System.exit(0);
                default: System.out.println("Invalid Choice!\n");
            }
        }
    }
}
