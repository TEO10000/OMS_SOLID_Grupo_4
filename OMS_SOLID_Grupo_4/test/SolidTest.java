import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
public class SolidTest {
    private static int passed;
    private static void check(String name, boolean ok) {
        if (!ok) throw new AssertionError(name);
        passed++; System.out.println("PASS: " + name);
    }
    public static void main(String[] args) {
        Order vip = new Order("V1", 10000, "VIP");
        check("VIP 20%", new DiscountCalculator().finalAmount(vip) == 8000);
        DiscountPolicy custom = new DiscountPolicy() {
            public boolean supports(Order o) { return "OTHER".equals(o.getCustomerType()); }
            public int percentage() { return 15; }
        };
        check("Extensible policy", new DiscountCalculator(Arrays.asList(custom)).finalAmount(new Order("X",10000,"OTHER")) == 8500);
        Payment immediate = new CreditCardPayment(), deferred = new DeferredPayment();
        check("Immediate contract", immediate.pay(8000) == 8000);
        check("Deferred contract", deferred.pay(8000) == 0);
        for (OrderRepository repo : Arrays.asList(new MemoryOrderRepository(), new ListOrderRepository())) {
            OrderService service = new OrderService(repo, new DiscountCalculator(), new InvoiceGenerator(), new OrderConfirmation(new EmailNotification()));
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            PrintStream original = System.out;
            long collected;
            try { System.setOut(new PrintStream(bytes)); collected = service.processOrder(vip, deferred); }
            finally { System.setOut(original); }
            String output = bytes.toString().replace("\r\n", "\n");
            String name = repo.getClass().getSimpleName();
            check(name + " deferred", collected == 0);
            check(name + " output", output.equals("INVOICE V1 | total cents=8000 | collected cents=0\nEMAIL: Order confirmed: V1\n"));
            check(name + " stored", service.findOrder("V1") == vip);
            check(name + " missing", service.findOrder("missing") == null);
            Order replacement = new Order("V1", 20000, "VIP");
            check(name + " immediate", service.processOrder(replacement, immediate) == 16000);
            check(name + " replacement", service.findOrder("V1") == replacement);
        }
        System.out.println("Passed: " + passed);
    }
}
