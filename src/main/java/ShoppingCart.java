import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<Cartitem> items;

    public ShoppingCart() {
        items = new ArrayList<>();
    }

    public void addProduct(shopping product, int quantity) {
        for (Cartitem item : items) {
            if (item.getProduct().getProductId().equals(product.getProductId())) {
                item.setQ(item.getQ() + quantity);
                return;
            }
        }
        items.add(new Cartitem(product, quantity));
    }

    public void removeProduct(String productId) {
        items.removeIf(item -> item.getProduct().getProductId().equals(productId));
    }

    public int getTotalCartPrice() {
        int total = 0;
        for (Cartitem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public void displayCart() {
        for (Cartitem item : items) {
            System.out.println(item.getProduct().getName() + " x " + item.getQ() +
                               " = " + item.getTotalPrice());
        }
        System.out.println("Total Cart Price: " + getTotalCartPrice());
    }
    

}

