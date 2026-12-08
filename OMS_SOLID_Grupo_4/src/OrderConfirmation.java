public class OrderConfirmation {
    private final NotificationService notifications;
    public OrderConfirmation(NotificationService notifications) { this.notifications = notifications; }
    public void send(Order order) { notifications.sendEmail("Order confirmed: " + order.getId()); }
}
