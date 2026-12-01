package bd.edu.seu.possystem.interfaces;

import bd.edu.seu.possystem.models.Purchase;
import java.util.List;

public interface PurchaseInterface {
    boolean addPurchase(Purchase purchase);
    List<Purchase> getAllPurchases();
}
