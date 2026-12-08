public interface DiscountPolicy {
    boolean supports(Order order);
    int percentage();
}
