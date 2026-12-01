import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CurrencyConverterApp {
    private static final Map<String, Double> MOCK_RATES = new HashMap<>();
    static {
        MOCK_RATES.put("USD", 1.0);
        MOCK_RATES.put("INR", 83.25);
        MOCK_RATES.put("EUR", 0.92);
        MOCK_RATES.put("GBP", 0.78);
        MOCK_RATES.put("JPY", 150.0);
    }

    private static boolean isSupported(String code) {
        return MOCK_RATES.containsKey(code.toUpperCase());
    }

    private static double getRate(String base, String target) {
        base = base.toUpperCase();
        target = target.toUpperCase();
        double baseRate = MOCK_RATES.getOrDefault(base, Double.NaN);
        double targetRate = MOCK_RATES.getOrDefault(target, Double.NaN);
        if (Double.isNaN(baseRate) || Double.isNaN(targetRate)) {
            throw new IllegalArgumentException("Unsupported currency code.");
        }
        return targetRate / baseRate;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Currency Converter (mock rates)");
        System.out.print("Enter base currency (e.g., USD): ");
        String base = sc.nextLine().trim().toUpperCase();
        if (!isSupported(base)) {
            System.out.println("Unsupported base currency. Supported: " + MOCK_RATES.keySet());
            return;
        }

        System.out.print("Enter target currency (e.g., INR): ");
        String target = sc.nextLine().trim().toUpperCase();
        if (!isSupported(target)) {
            System.out.println("Unsupported target currency. Supported: " + MOCK_RATES.keySet());
            return;
        }

        System.out.print("Enter amount: ");
        String amtStr = sc.nextLine().trim();
        double amount;
        try {
            amount = Double.parseDouble(amtStr);
            if (amount <= 0) {
                System.out.println("Amount must be positive.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
            return;
        }

        System.out.println("Fetching exchange rate...");
        double rate = getRate(base, target);
        double converted = amount * rate;

        System.out.printf("Current rate: 1 %s = %.6f %s%n", base, rate, target);
        System.out.printf("Converted amount: %.2f %s = %.2f %s%n", amount, base, converted, target);
    }
}
