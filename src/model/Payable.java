package model;
import java.math.BigDecimal;
public interface Payable {
    BigDecimal calculateTotal();
    void markPaid();
    default String paymentMessage() { return "Please retain the payment receipt."; }
}
