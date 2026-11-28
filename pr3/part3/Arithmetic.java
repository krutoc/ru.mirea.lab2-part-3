package pr3.part3;

import java.math.BigDecimal;
import java.math.MathContext;

final class Arithmetic {
    private Arithmetic() {}

    static String calculate(String left, String right, String operation) {
        BigDecimal a = new BigDecimal(left.strip().replace(',', '.'));
        BigDecimal b = new BigDecimal(right.strip().replace(',', '.'));
        BigDecimal result = switch (operation) {
            case "+" -> a.add(b);
            case "-" -> a.subtract(b);
            case "*" -> a.multiply(b);
            case "/" -> a.divide(b, MathContext.DECIMAL64);
            default -> throw new IllegalArgumentException("Неизвестная операция");
        };
        return result.stripTrailingZeros().toPlainString();
    }
}
