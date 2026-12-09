// Practical 10: Class, Object, and Constructors (Default, Parameterized, Copy)

class Student {
    String name;
    int rollNo;

    // Default constructor
    Student() {
        name = "Unknown";
        rollNo = 0;
    }

    // Parameterized constructor
    Student(String n, int r) {
        name = n;
        rollNo = r;
    }

    // Copy constructor
    Student(Student s) {
        name = s.name;
        rollNo = s.rollNo;
    }

    void display() {
        System.out.println("Name: " + name + ", Roll No: " + rollNo);
    }
}

public class P10_ClassObjectConstructors {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Vedang", 101);
        Student s3 = new Student(s2);

        System.out.print("Default Constructor -> ");
        s1.display();
        System.out.print("Parameterized Constructor -> ");
        s2.display();
        System.out.print("Copy Constructor -> ");
        s3.display();
    }
}
