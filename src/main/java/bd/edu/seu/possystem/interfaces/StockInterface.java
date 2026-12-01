package bd.edu.seu.possystem.interfaces;

import bd.edu.seu.possystem.models.Stock;
import java.util.List;

public interface StockInterface {
    List<Stock> getAllStock();
    boolean updateStockLevel(String productId, int newQuantity);
}
