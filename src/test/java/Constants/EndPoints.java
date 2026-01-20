package Constants;

public class EndPoints {

    public static final String PAYMENT_SUMMARY =
            "/payment/summary";

    public static final String DELETE_PAYMENT =
            "/payment/deletePayment";

    public static final String REGISTER_PAYMENT =
            "/payment/registerPayment";

    public static final String UPDATE_PAYMENT =
            "/payment/registerPayment/{paymentId}";

    public static final String APPLY_PAYMENT_INVOICE =
            "/payment/applyPayment/invoices/{paymentId}";

    public static final String APPLY_PAYMENT_LEGS =
            "/payment/applyPayment/legs/{paymentId}";

    public static final String APPLY_PAYMENT_INFO_INVOICE =
            "/payment/applyPaymentInfo/invoices/{paymentId}";

    public static final String APPLY_PAYMENT_INFO_LEGS =
            "/payment/applyPaymentInfo/legs/{paymentId}";
}
