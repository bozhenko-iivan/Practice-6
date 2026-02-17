import java.util.Objects;

public class LooseCheckoutProcessor {
    private final PaymentGateway gateway;
    private final NotificationService notifier;

    public LooseCheckoutProcessor(PaymentGateway gateway, NotificationService notifier) {
        this.gateway = Objects.requireNonNull(gateway, "gateway cannot be null");
        this.notifier = Objects.requireNonNull(notifier, "notifier cannot be null");
    }

    public PaymentResult checkout(Order order, PaymentDetails details, Email email) {
        Money total = order.total();
        PaymentResult result = gateway.charge(total, details);
        if (result.isSuccess()) {
            notifier.sendReceipt(email, total);
        }
        return result;
    }
}