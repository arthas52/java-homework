package semester1.practice13.homework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

class Product {
    private String sku;
    private String name;
    private double price;

    public Product(String sku, String name, double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Ціна має бути більшою за 0");
        }
        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return sku + " (" + name + ", " + price + " грн)";
    }
}

class Warehouse {
    private HashMap<String, Product> catalog = new HashMap<>();
    private HashMap<String, Integer> stock = new HashMap<>();

    public boolean addProduct(Product p, int initialQty) {
        if (p == null || initialQty < 0 || catalog.containsKey(p.getSku())) {
            return false;
        }
        catalog.put(p.getSku(), p);
        stock.put(p.getSku(), initialQty);
        return true;
    }

    public boolean restock(String sku, int amount) {
        if (catalog.containsKey(sku) && amount > 0) {
            stock.put(sku, stock.getOrDefault(sku, 0) + amount);
            return true;
        }
        return false;
    }

    public boolean sell(String sku, int qty) {
        if (qty > 0 && stock.getOrDefault(sku, 0) >= qty) {
            stock.put(sku, stock.get(sku) - qty);
            return true;
        }
        return false;
    }

    public int removeOutOfStock() {
        int removed = 0;
        Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() == 0) {
                catalog.remove(entry.getKey());
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalInventoryValue() {
        double total = 0;
        for (Map.Entry<String, Integer> entry : stock.entrySet()) {
            total += catalog.get(entry.getKey()).getPrice() * entry.getValue();
        }
        return total;
    }

    public int getQuantity(String sku) {
        return stock.getOrDefault(sku, 0);
    }

    public Product getProduct(String sku) {
        return catalog.get(sku);
    }

    public HashMap<String, Integer> getStockCopy() {
        return new HashMap<>(stock);
    }
}

public class Task2WarehouseInventory {
    public static void main(String[] args) {
        Warehouse w = new Warehouse();
        w.addProduct(new Product("SKU-1", "Ноутбук Lenovo", 28000.0), 3);
        w.addProduct(new Product("SKU-2", "Мишка Logitech", 1200.0), 5);
        w.addProduct(new Product("SKU-3", "Клавіатура Keychron", 3500.0), 2);
        w.addProduct(new Product("SKU-4", "Кабель USB-C", 250.0), 4);

        System.out.println("================ 📦 СКЛАД ТОВАРІВ (WAREHOUSE) ================");
        System.out.println(String.format(Locale.US, "Початкова вартість складу (%d позиції): %.2f грн",
                w.getStockCopy().size(), w.getTotalInventoryValue()));
        System.out.println();
        System.out.println("--- Операції руху товарів ---");

        if (w.restock("SKU-2", 3)) {
            System.out.println("  ➕ " + String.format("%-25s", "Поповнення SKU-2 (+3 шт.)")
                    + " -> залишок: " + w.getQuantity("SKU-2"));
        }
        if (w.sell("SKU-1", 1)) {
            System.out.println("  ✅ " + String.format("%-25s", "Продаж SKU-1 (-1 шт.)")
                    + " -> залишок: " + w.getQuantity("SKU-1"));
        }
        if (w.sell("SKU-3", 2)) {
            System.out.println("  ✅ " + String.format("%-25s", "Продаж SKU-3 (-2 шт.)")
                    + " -> залишок: " + w.getQuantity("SKU-3"));
        }
        if (!w.sell("SKU-4", 10)) {
            System.out.println("  ⚠️ Відхилено продаж SKU-4 (10 шт.) — на складі лише "
                    + w.getQuantity("SKU-4") + " шт.!");
        }
        if (w.sell("SKU-4", 4)) {
            System.out.println("  ✅ " + String.format("%-25s", "Продаж SKU-4 (-4 шт.)")
                    + " -> залишок: " + w.getQuantity("SKU-4"));
        }

        System.out.println();
        System.out.println("--- Очищення нульових залишків через Iterator ---");
        ArrayList<String> zero = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : w.getStockCopy().entrySet()) {
            if (entry.getValue() == 0) {
                zero.add(entry.getKey());
            }
        }
        Collections.sort(zero);
        int removed = w.removeOutOfStock();
        System.out.println("  🗑️ Видалено позицій із залишком 0: " + removed + " (" + String.join(", ", zero) + ")");

        ArrayList<String> skus = new ArrayList<>(w.getStockCopy().keySet());
        Collections.sort(skus);
        System.out.println("  • Активних позицій залишилось: " + skus.size());
        for (String sku : skus) {
            Product p = w.getProduct(sku);
            int qty = w.getQuantity(sku);
            System.out.println("  • " + sku + " (" + p.getName() + "): " + qty + " шт. x "
                    + String.format(Locale.US, "%-8s", String.format(Locale.US, "%.2f", p.getPrice()))
                    + " = " + String.format(Locale.US, "%.2f", p.getPrice() * qty) + " грн");
        }
        System.out.println(String.format(Locale.US, "  💰 Підсумкова вартість складу: %.2f грн",
                w.getTotalInventoryValue()));
        System.out.println("==============================================================");
    }
}