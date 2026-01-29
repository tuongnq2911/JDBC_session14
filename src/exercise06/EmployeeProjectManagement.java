package exercise06;

import until.ConnectionDB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

public class EmployeeProjectManagement {
    public void assignEmployeeToProject(int employeeID, int projectID){
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.getConnection();
            if (conn != null) {
                conn.setAutoCommit(false);
                stmt = conn.prepareCall("{call assign_employee_to_project(?,?,?)}");
                stmt.setInt(1, employeeID);
                stmt.setInt(2, projectID);
                stmt.registerOutParameter(3, java.sql.Types.VARCHAR);
                stmt.executeUpdate();
                String result = stmt.getString(3);
                System.out.println(result);
                conn.commit();
            }
        }catch(Exception e){
            if (conn != null){
                try {
                    conn.rollback();
                }catch (SQLException sqlEx){
                    sqlEx.printStackTrace();
                }
            }
            throw new RuntimeException(e);
        }
        finally{
            ConnectionDB.closeConnection(conn);
        }
    }
}
