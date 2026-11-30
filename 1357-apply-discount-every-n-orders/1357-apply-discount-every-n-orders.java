import java.util.*;

class Cashier {

    int n;
    int discount;
    int count = 0;

    HashMap<Integer, Integer> map = new HashMap<>();

    public Cashier(int n, int discount,
                   int[] products, int[] prices) {

        this.n = n;
        this.discount = discount;

        // Store product ID and price
        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {

        count++;

        double total = 0;

        // Calculate total bill
        for (int i = 0; i < product.length; i++) {

            int price = map.get(product[i]);

            total += price * amount[i];
        }

        // Apply discount on every nth customer
        if (count % n == 0) {

            total = total - (total * discount / 100.0);
        }

        return total;
    }
}