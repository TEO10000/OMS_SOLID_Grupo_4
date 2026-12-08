public class OrderService {
    private final OrderRepository repository;
    private final DiscountCalculator discounts;
    private final InvoiceGenerator invoices;
    private final OrderConfirmation confirmation;
    public OrderService(OrderRepository repository, DiscountCalculator discounts,
                        InvoiceGenerator invoices, OrderConfirmation confirmation) {
        this.repository = repository;
        this.discounts = discounts;
        this.invoices = invoices;
        this.confirmation = confirmation;
    }
    public long processOrder(Order order, Payment payment) {
        long amount = discounts.finalAmount(order);
        long collected = payment.pay(amount);
        repository.save(order);
        System.out.println(invoices.generateInvoice(order, amount, collected));
        confirmation.send(order);
        return collected;
    }
    public Order findOrder(String id) { return repository.find(id); }
}
