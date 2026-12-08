public class PremiumDiscount implements DiscountPolicy {
    public boolean supports(Order order) { return "PREMIUM".equals(order.getCustomerType()); }
    public int percentage() { return 10; }
}
