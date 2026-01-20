package Utils;

public class TestDataSource {

    private static final ThreadLocal<String> paymentId = new ThreadLocal<>();

    public static void setPaymentId(String id) {
        paymentId.set(id);
    }

    public static String getPaymentId() {
        return paymentId.get();
    }

    public static void clear() {
        paymentId.remove();
    }
}