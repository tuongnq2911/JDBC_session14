package exercise01;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        StudentManagement studentManagement = new StudentManagement();
        List<Student> students =  Arrays.asList(
                new Student(0,"Nguyễn Văn A", 20),
                new Student(1,"Trần Thị B", 22),
                new Student(2,"Lê Văn C",19)
        );
        studentManagement.addStudent(students);
    }
}
