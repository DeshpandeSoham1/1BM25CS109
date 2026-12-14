import java.util.Scanner;
enum Result {
    PASS, FAIL, ABSENT
}
class Student {

    String usn, name;
    Integer marks;
    Result status;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        usn = sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Marks: ");
        marks = sc.nextInt(); 
        if (marks == -1)
            status = Result.ABSENT;
        else if (marks >= 40)
            status = Result.PASS;
        else
            status = Result.FAIL;
    }
    void display() {

        int m = marks; 
        System.out.println("\nUSN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + m);
        System.out.println("Result: " + status);
    }
}
class Enum {
    public static void main(String[] args) {

        Student s = new Student();

        s.accept();
        s.display();
    }
}
