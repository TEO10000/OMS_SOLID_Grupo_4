import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
public class DiscountCalculator {
    private final List<DiscountPolicy> policies;
    public DiscountCalculator() { this(Arrays.asList(new RegularDiscount(), new PremiumDiscount(), new VipDiscount())); }
    public DiscountCalculator(List<DiscountPolicy> policies) { this.policies = new ArrayList<>(policies); }
    public long finalAmount(Order order) {
        for (DiscountPolicy policy : policies) {
            if (policy.supports(order)) return order.getTotalCents() - order.getTotalCents() * policy.percentage() / 100;
        }
        return order.getTotalCents();
    }
}
