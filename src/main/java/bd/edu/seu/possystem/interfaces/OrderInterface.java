package bd.edu.seu.possystem.interfaces;

import bd.edu.seu.possystem.models.Order;
import java.util.List;

public interface OrderInterface {
    boolean saveOrder(Order order);
    List<Order> getAllOrders();
}
