package exercise05;

import com.mysql.cj.x.protobuf.MysqlxCrud;
import until.ConnectionDB;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

public class OrderManagement {
    public void placeOrder(int customerID, BigDecimal totalAmount, int productID, int quantity) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.getConnection();
            if (conn != null) {
                conn.setAutoCommit(false);
                stmt = conn.prepareCall("{call place_order(?,?,?,?,?)}");
                stmt.setInt(1, customerID);
                stmt.setBigDecimal(2, totalAmount);
                stmt.setInt(3, productID);
                stmt.setInt(4, quantity);
                stmt.registerOutParameter(5, java.sql.Types.VARCHAR);
                stmt.executeUpdate();
                String result = stmt.getString(5);
                System.out.println(result);
                conn.commit();
            }
        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException sqlException) {
                    sqlException.printStackTrace();
                }
            }
            throw new RuntimeException(e);
        }
        finally {
            ConnectionDB.closeConnection(conn);
        }
    }
}
