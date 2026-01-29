package exercise04;

import until.ConnectionDB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class BankManagement {
    public void transfer(int id_from, int id_to, double amount) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.getConnection();
            if (conn != null) {
                conn.setAutoCommit(false);
                stmt = conn.prepareCall("{call transfer_funds(?,?,?,?)}");
                stmt.setInt(1, id_from);
                stmt.setInt(2, id_to);
                stmt.setDouble(3, amount);
                stmt.registerOutParameter(4, Types.VARCHAR);
                stmt.executeUpdate();
                conn.commit();
                String result = stmt.getString(4);
                System.out.println(result);
            }
        }catch (Exception e){
            try {
                if (conn != null) {
                    conn.rollback();
                }
            }catch (SQLException e1){
                throw  new RuntimeException(e1);
            }
            System.err.println("Chuyển tiền thất bại!!");
        }
        finally {
            ConnectionDB.closeConnection(conn);
        }
    }
}
