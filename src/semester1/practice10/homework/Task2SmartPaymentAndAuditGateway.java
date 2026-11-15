package semester1.practice10.homework;

import java.util.Locale;

public class Task2SmartPaymentAndAuditGateway {

    public static void main(String[] args) {
        System.out.println("================ ПРОЦЕСИНГОВИЙ ЦЕНТР FINTECH (POLYMORPHISM & INTERFACES) ================");

        AbstractPaymentTransaction[] ledger = {
                new PremiumCardPayment("TX-101", 20000.0, "4111 **** **** 1111"),
                new CryptoUsdtPayment("TX-102", 8500.0, "0x9f8a...c4", 18),
                new TaxTreasuryPayment("TX-103", 5000.0, "TAX-2026")
        };

        System.out.println("[1. ПРОВЕДЕННЯ ПАКЕТУ ТРАНЗАКЦІЙ (final process())]:");
        double totalTurnover = 0;
        double totalFees = 0;
        for (AbstractPaymentTransaction tx : ledger) {
            if (tx.process()) {
                System.out.println("  ✅ [" + tx.getTxId() + " | " + tx.getPaymentChannel() + "] Сума: "
                        + money(tx.getBaseAmountUah()) + " грн | Комісія: " + money(tx.calculateFee())
                        + " грн | Всього: " + money(tx.getTotalCharged()) + " грн");
                totalTurnover += tx.getBaseAmountUah();
                totalFees += tx.calculateFee();
            } else {
                System.out.println("  ❌ [" + tx.getTxId() + "] Транзакцію відхилено");
            }
        }

        System.out.println();
        System.out.println("[2. АВТОМАТИЧНИЙ АУДИТ МОЖЛИВОСТЕЙ (Pattern Matching instanceof)]:");
        double totalCashback = 0;
        for (AbstractPaymentTransaction tx : ledger) {
            if (tx instanceof CashbackCapable cb) {
                double raw = tx.getBaseAmountUah() * cb.getCashbackRate();
                double paid = cb.calculateCashback(tx.getBaseAmountUah());
                String percent = String.format(Locale.US, "%.0f%%", cb.getCashbackRate() * 100);
                if (raw > paid) {
                    System.out.println("  💰 [CashbackCapable] " + tx.getTxId() + ": розрахунковий " + percent
                            + " = " + String.format(Locale.US, "%.0f", raw) + " грн -> нараховано " + money(paid)
                            + " грн (Ліміт MAX_CASHBACK_UAH!)");
                } else {
                    System.out.println("  💰 [CashbackCapable] " + tx.getTxId() + ": нараховано " + percent
                            + " = " + money(paid) + " грн");
                }
                totalCashback += paid;
            }
            if (tx instanceof BlockchainVerifiable bc) {
                System.out.println("  ⛓️ [BlockchainVerifiable] " + tx.getTxId() + ": Hash=" + bc.getTxHash()
                        + ", Підтверджень=" + bc.getConfirmations() + " (Finalized: " + bc.isFinalized() + ")");
            }
            if (tx instanceof Refundable rf) {
                boolean refunded = rf.requestRefund("Подвійне списання");
                System.out.println("  🔄 [Refundable] Спроба повернення " + tx.getTxId() + " ('Подвійне списання'): "
                        + (refunded ? "УСПІШНО ПОВЕРНЕНО!" : "ВІДМОВЛЕНО"));
            }
        }

        System.out.println();
        System.out.println("[ПІДСУМКОВИЙ ЗВІТ ШЛЮЗУ]:");
        System.out.println("  Сумарний базовий оборот:  " + money(totalTurnover) + " грн");
        System.out.println("  Сумарна комісія шлюзу:      " + money(totalFees) + " грн");
        System.out.println("  Сумарний виплачений кешбек: " + money(totalCashback) + " грн");
        System.out.println("=========================================================================================");
    }

    private static String money(double value) {
        return String.format(Locale.US, "%.2f", value);
    }
}

interface CashbackCapable {
    double MAX_CASHBACK_UAH = 500.0;

    double getCashbackRate();

    default double calculateCashback(double baseAmount) {
        return Math.min(MAX_CASHBACK_UAH, baseAmount * getCashbackRate());
    }
}

interface Refundable {
    boolean requestRefund(String reason);

    boolean isRefunded();
}

interface BlockchainVerifiable {
    String getTxHash();

    int getConfirmations();

    default boolean isFinalized() {
        return getConfirmations() >= 12;
    }
}

abstract class AbstractPaymentTransaction {
    private final String txId;
    private final double baseAmountUah;
    private boolean processed;

    public AbstractPaymentTransaction(String txId, double baseAmountUah) {
        this.txId = txId;
        this.baseAmountUah = baseAmountUah;
    }

    public String getTxId() {
        return txId;
    }

    public double getBaseAmountUah() {
        return baseAmountUah;
    }

    public boolean isProcessed() {
        return processed;
    }

    public abstract double calculateFee();

    public abstract String getPaymentChannel();

    public final boolean process() {
        if (baseAmountUah <= 0 || processed) {
            return false;
        }
        processed = true;
        return true;
    }

    public final double getTotalCharged() {
        return baseAmountUah + calculateFee();
    }
}

class PremiumCardPayment extends AbstractPaymentTransaction implements CashbackCapable, Refundable {
    private final String maskedPan;
    private boolean refunded;

    public PremiumCardPayment(String txId, double baseAmountUah, String maskedPan) {
        super(txId, baseAmountUah);
        this.maskedPan = maskedPan;
    }

    @Override
    public double calculateFee() {
        return getBaseAmountUah() * 0.01;
    }

    @Override
    public String getPaymentChannel() {
        return "Visa Infinite";
    }

    @Override
    public double getCashbackRate() {
        return 0.03;
    }

    @Override
    public boolean requestRefund(String reason) {
        if (isProcessed() && !refunded) {
            refunded = true;
            return true;
        }
        return false;
    }

    @Override
    public boolean isRefunded() {
        return refunded;
    }
}

class CryptoUsdtPayment extends AbstractPaymentTransaction implements CashbackCapable, BlockchainVerifiable {
    private final String txHash;
    private final int confirmations;

    public CryptoUsdtPayment(String txId, double baseAmountUah, String txHash, int confirmations) {
        super(txId, baseAmountUah);
        this.txHash = txHash;
        this.confirmations = confirmations;
    }

    @Override
    public double calculateFee() {
        return 40.0;
    }

    @Override
    public String getPaymentChannel() {
        return "USDT TRC-20";
    }

    @Override
    public double getCashbackRate() {
        return 0.01;
    }

    @Override
    public String getTxHash() {
        return txHash;
    }

    @Override
    public int getConfirmations() {
        return confirmations;
    }
}

final class TaxTreasuryPayment extends AbstractPaymentTransaction implements Refundable {
    private final String taxCode;
    private boolean refunded;

    public TaxTreasuryPayment(String txId, double baseAmountUah, String taxCode) {
        super(txId, baseAmountUah);
        this.taxCode = taxCode;
    }

    @Override
    public double calculateFee() {
        return 0.0;
    }

    @Override
    public String getPaymentChannel() {
        return "ДержКазначейство";
    }

    @Override
    public boolean requestRefund(String reason) {
        if (isProcessed() && !refunded) {
            refunded = true;
            return true;
        }
        return false;
    }

    @Override
    public boolean isRefunded() {
        return refunded;
    }
}