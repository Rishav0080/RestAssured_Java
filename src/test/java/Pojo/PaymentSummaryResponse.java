package Pojo;

import java.util.List;

public class PaymentSummaryResponse {

    private int totalPayments;
    private double totalAmount;
    private List<PaymentItem> payments;

    public static class PaymentItem {
        private String paymentId;
        private double amount;
        private String status;

        public String getPaymentId() {
            return paymentId;
        }
        public void setPaymentId(String paymentId) {
            this.paymentId = paymentId;
        }

        public double getAmount() {
            return amount;
        }
        public void setAmount(double amount) {
            this.amount = amount;
        }

        public String getStatus() {
            return status;
        }
        public void setStatus(String status) {
            this.status = status;
        }
    }

    public int getTotalPayments() {
        return totalPayments;
    }
    public void setTotalPayments(int totalPayments) {
        this.totalPayments = totalPayments;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public List<PaymentItem> getPayments() {
        return payments;
    }
    public void setPayments(List<PaymentItem> payments) {
        this.payments = payments;
    }
}
