public class RegularDiscount implements DiscountPolicy {
    public boolean supports(Order order) { return "REGULAR".equals(order.getCustomerType()); }
    public int percentage() { return 5; }
}
