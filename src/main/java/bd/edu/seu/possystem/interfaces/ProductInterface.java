package bd.edu.seu.possystem.interfaces;

import bd.edu.seu.possystem.models.Product;
import java.util.List;

public interface ProductInterface {
    List<Product> getAllProducts();
    boolean addProduct(Product product);
    boolean updateStock(String productId, int quantityChange);
    boolean deleteProduct(String productId);
}
