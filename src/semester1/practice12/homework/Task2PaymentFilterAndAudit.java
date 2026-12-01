package semester1.practice11.homework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;

public class Task2PaymentFilterAndAudit {

    public static void main(String[] args) {
        System.out.println("================ 🛡️ БАНКІВСЬКИЙ ПЛАТІЖНИЙ ФІЛЬТР 🛡️ ================");

        HashSet<String> blocked = new HashSet<>(Arrays.asList("ScamShop", "FakeStore"));
        PaymentProcessor processor = new PaymentProcessor(blocked, 20000.0);

        processor.addPayment(new CardPayment("P-01", "Rozetka", 4000.0));
        processor.addPayment(new TransferPayment("P-02", "Comfy", 10000.0));
        processor.addPayment(new CardPayment("P-01", "Rozetka", 4000.0));
        processor.addPayment(new TransferPayment("P-03", "ScamShop", 5000.0));
        processor.addPayment(new CardPayment("P-04", "LuxWatch", 25000.0));
        processor.addPayment(new CardPayment("P-05", "Rozetka", 2000.0));
        processor.addPayment(new TransferPayment("P-06", "Allo", 5000.0));

        System.out.println("Чорний список магазинів [" + processor.getBlockedShopsCopy().size() + "]: "
                + processor.getBlockedShopsCopy());
        System.out.println("Ліміт одного платежу: " + format(20000.0) + " грн | Вхідних платежів: "
                + processor.getPaymentsCopy().size());
        System.out.println();

        System.out.println("--- Очищення черги через Iterator.remove() ---");
        int removed = processor.cleanPayments();

        System.out.println();
        ArrayList<Payment> approved = processor.getPaymentsCopy();
        System.out.println("--- Схвалені платежі (залишилось " + approved.size() + ") ---");
        for (Payment p : approved) {
            System.out.println("  ✅ " + p.getId() + " | " + p.getShopName() + " | Сума: " + format(p.getAmount())
                    + " | Комісія: " + format(p.calculateFee()) + " | Нетто: " + format(p.getNetAmount()) + " грн");
        }

        System.out.println();
        System.out.println("--- Фінансовий підсумок ---");
        System.out.println("Видалено платежів: " + removed + " | Схвалено: " + approved.size());
        System.out.println("Загальна сума (брутто): " + format(processor.getTotalGross()) + " грн");
        System.out.println("Загальна комісія:       " + format(processor.getTotalFees()) + " грн");
        System.out.println("Чиста сума (нетто):     " + format(processor.getTotalGross() - processor.getTotalFees()) + " грн");
        HashSet<String> shops = processor.getApprovedShops();
        System.out.println("Унікальні магазини [" + shops.size() + "]: " + shops);
        System.out.println("====================================================================");
    }

    static String format(double value) {
        return String.format(Locale.US, "%.2f", value);
    }
}

abstract class Payment {
    private final String id;
    private final String shopName;
    private final double amount;

    public Payment(String id, String shopName, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сума платежу має бути додатною");
        }
        this.id = id;
        this.shopName = shopName;
        this.amount = amount;
    }

    public String getId() {
        return id;
    }

    public String getShopName() {
        return shopName;
    }

    public double getAmount() {
        return amount;
    }

    public abstract double calculateFee();

    public double getNetAmount() {
        return amount - calculateFee();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Payment other)) {
            return false;
        }
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class CardPayment extends Payment {
    public CardPayment(String id, String shopName, double amount) {
        super(id, shopName, amount);
    }

    @Override
    public double calculateFee() {
        return getAmount() * 0.015;
    }
}

class TransferPayment extends Payment {
    public TransferPayment(String id, String shopName, double amount) {
        super(id, shopName, amount);
    }

    @Override
    public double calculateFee() {
        return getAmount() * 0.02 + 20.0;
    }
}

class PaymentProcessor {
    private final ArrayList<Payment> payments = new ArrayList<>();
    private final HashSet<String> blockedShops;
    private final double maxLimit;

    public PaymentProcessor(HashSet<String> blockedShops, double maxLimit) {
        this.blockedShops = new HashSet<>(blockedShops);
        this.maxLimit = maxLimit;
    }

    public void addPayment(Payment p) {
        if (p != null) {
            payments.add(p);
        }
    }

    public HashSet<String> getBlockedShopsCopy() {
        return new HashSet<>(blockedShops);
    }

    public ArrayList<Payment> getPaymentsCopy() {
        return new ArrayList<>(payments);
    }

    public int cleanPayments() {
        HashSet<String> seenIds = new HashSet<>();
        int removed = 0;
        Iterator<Payment> it = payments.iterator();
        while (it.hasNext()) {
            Payment p = it.next();
            String info = p.getId() + " | " + p.getShopName() + " (" + Task2PaymentFilterAndAudit.format(p.getAmount()) + " грн)";
            if (!seenIds.add(p.getId())) {
                System.out.println("  ❌ [ДУБЛІКАТ]      " + info + " — видалено!");
                it.remove();
                removed++;
            } else if (blockedShops.contains(p.getShopName())) {
                System.out.println("  ❌ [ЧОРНИЙ СПИСОК] " + info + " — видалено!");
                it.remove();
                removed++;
            } else if (p.getAmount() > maxLimit) {
                System.out.println("  ❌ [ПОНАД ЛІМІТ]   " + info + " — видалено!");
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalGross() {
        double total = 0;
        for (Payment p : payments) {
            total += p.getAmount();
        }
        return total;
    }

    public double getTotalFees() {
        double total = 0;
        for (Payment p : payments) {
            total += p.calculateFee();
        }
        return total;
    }

    public HashSet<String> getApprovedShops() {
        HashSet<String> shops = new HashSet<>();
        for (Payment p : payments) {
            shops.add(p.getShopName());
        }
        return shops;
    }
}