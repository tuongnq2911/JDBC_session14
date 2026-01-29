package exercise02;

import exercise01.Student;
import exercise01.StudentManagement;

public class Main {
    public static void main(String[] args) {
        StudentManagement studentManagement = new StudentManagement();
        Student student = new Student(1,"Nguyễn Văn B",19);
        studentManagement.updateStudent(student);
    }
}
