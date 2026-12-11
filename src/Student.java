public class Student {
    Student () {}
    Student (int n) {}
    Student (String m) {}
    String course_Name = "OOP";
    String name = "Sean";
    int studentId = 12345;
    String email = "sean@gmail.com";

    void getAdmn () {
        System.out.println("Get details");
        System.out.println(course_Name);
        System.out.println(name);
        System.out.println(studentId);
        System.out.println(email);
    }

    public static void main(String [] args) {
        Student std1 = new Student();
        std1.getAdmn();
    }
}