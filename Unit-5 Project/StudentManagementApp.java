import java.util.ArrayList;

class Course {
    private String courseName;
    private int credits;

    public Course(String courseName, int credits) {
        this.courseName = courseName;
        this.credits = credits;
    }

    public void display() {
        System.out.println(courseName + " (" + credits + " credits)");
    }
}

class Student {
    private String name;
    private int rollNo;
    private int age;
    protected ArrayList<Course> courses;

    public Student(String name, int rollNo, int age) {
        this.name = name;
        this.rollNo = rollNo;
        this.age = age;
        courses = new ArrayList<>();
    }

    public void addCourse(Course c) {
        courses.add(c);
    }

    public void displayCourses() {
        for (Course c : courses) {
            c.display();
        }
    }

    public void displayDetails() {
        System.out.println("Name: " + name + ", Roll No: " + rollNo + ", Age: " + age);
    }
}

class UndergraduateStudent extends Student {
    public UndergraduateStudent(String name, int rollNo, int age) {
        super(name, rollNo, age);
    }

    @Override
    public void displayDetails() {
        System.out.println("[Undergraduate Student]");
        super.displayDetails();
    }
}

class PostgraduateStudent extends Student {
    public PostgraduateStudent(String name, int rollNo, int age) {
        super(name, rollNo, age);
    }

    @Override
    public void displayDetails() {
        System.out.println("[Postgraduate Student]");
        super.displayDetails();
    }
}

public class StudentManagementApp {
    public static void main(String[] args) {
        Course ds = new Course("Data Structures", 4);
        Course java = new Course("Java Programming", 3);
        Course ml = new Course("Machine Learning", 5);

        Student s1 = new UndergraduateStudent("Alice", 101, 20);
        Student s2 = new PostgraduateStudent("Bob", 201, 25);

        s1.addCourse(ds);
        s1.addCourse(java);

        s2.addCourse(java);
        s2.addCourse(ml);

        System.out.println("--- Student Details ---\n");
        s1.displayDetails();
        s1.displayCourses();
        System.out.println();
        s2.displayDetails();
        s2.displayCourses();
    }
}