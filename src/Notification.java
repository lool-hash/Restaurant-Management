public class Notification {
    public static void sendOfferNotification(String customerId, String message) {
        System.out.println("[Notification to Customer " + customerId + "]: " + message);
    }

    public static void sendGiftNotification(String customerId, String message) {
        System.out.println("[Gift Notification to Customer " + customerId + "]: " + message);
    }
}