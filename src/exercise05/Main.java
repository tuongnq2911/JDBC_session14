package exercise05;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        OrderManagement orderManagement = new OrderManagement();
        orderManagement.placeOrder(1, BigDecimal.valueOf(30000000),2,5);
    }
}
