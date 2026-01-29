package exercise03;

import exercise01.StudentManagement;
import utils.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManagement studentManagement = new StudentManagement();
        studentManagement.deleteStudentByAge(Scanner.scanner);
    }
}
