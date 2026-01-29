package exercise01;

import until.ConnectionDB;
import validation.Validator;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class StudentManagement {
    public void addStudent(List<Student> students) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.getConnection();
            if (conn != null) {
                conn.setAutoCommit(false);
                for (Student student : students) {
                    stmt = conn.prepareCall("{call add_students(?,?)}");
                    stmt.setString(1, student.getName());
                    stmt.setInt(2, student.getAge());
                    stmt.executeUpdate();
                }
                conn.commit();
                System.out.println("Student Added Successfully!");
            }
        }catch(SQLException e) {
            try {
                conn.rollback();
                System.out.println("Error Rollback Successfully!");
            }catch(SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }
        finally{
            ConnectionDB.closeConnection(conn);
        }
    }

    public void updateStudent(Student students) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.getConnection();
            if (conn != null) {
                conn.setAutoCommit(false);
                stmt = conn.prepareCall("{call update_student(?,?,?)}");
                stmt.setInt(1,students.getId());
                stmt.setString(2,students.getName());
                stmt.setInt(3,students.getAge());
                stmt.executeUpdate();

                conn.commit();
                System.out.println("Student Updated Successfully!");
            }
        }catch (SQLException e){
            try {
                conn.rollback();
                System.out.println("Error Rollback Successfully!");
            }catch(SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }finally{
            ConnectionDB.closeConnection(conn);
        }
    }

    public void deleteStudentByAge(Scanner scanner) {
        int delAge = Validator.getInt(scanner,"Nhập tuổi để xóa những học sinh có độ tuổi nhỏ hơn :");
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.getConnection();
            if (conn != null) {
                conn.setAutoCommit(false);
                stmt = conn.prepareCall("{call delete_students_by_age(?)}");
                stmt.setInt(1, delAge);
                int result = stmt.executeUpdate();
                conn.commit();
                if(result == 0) {
                    System.out.println("Không tìm thấy học sinh nào có độ tuổi nhỏ hơn !" + delAge);
                }else {
                    System.out.println("Xoá thành công "+ result + "học sinh có độ tuổi nhỏ hơn: "+delAge);
                }
            }
        }catch(SQLException e) {
            try {
                conn.rollback();
                System.out.println("Error Rollback Successfully!");
            }catch(SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }finally{
            ConnectionDB.closeConnection(conn);
        }
    }
}
