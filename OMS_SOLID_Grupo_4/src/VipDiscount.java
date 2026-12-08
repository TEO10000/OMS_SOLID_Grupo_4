public class VipDiscount implements DiscountPolicy {
    public boolean supports(Order order) { return "VIP".equals(order.getCustomerType()); }
    public int percentage() { return 20; }
}
