package Test;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pojo.*;
import PaymentService.PaymentService;
import Utils.TestDataSource;

public class PaymentTest extends BaseTest {

    @Test(priority = 1)
    public void registerPaymentTest() {

        RegisterPaymentRequest request = new RegisterPaymentRequest();
        request.setAccountId(857);
        request.setAccountName("Rishav Kaundal");
        request.setPaymentType("check");
        request.setPaymentDate("01/20/2026");
        request.setReference("Risv_123");
        request.setPaymentNo("CREF 123");
        request.setAmount(100000);
        request.setNotes("Testing");

        RegisterPaymentResponse response =
                PaymentService.registerPayment(request);

        Assert.assertNotNull(response.getPaymentId());
        TestDataSource.setPaymentId(response.getPaymentId());

        System.out.println("Payment created: " + response.getPaymentId());
    }

    @Test(priority = 2, dependsOnMethods = "registerPaymentTest")
    public void updatePaymentTest() {

        UpdatePaymentRequest request = new UpdatePaymentRequest();
        request.setVersion(1);
        request.setPaymentType("check");
        request.setPaymentDate("01/20/2026");
        request.setReference("Rishav_123");
        request.setPaymentNo("CREF 123");
        request.setAmount(5000);
        request.setNotes("Testing");

        PaymentService.updatePayment(
                TestDataSource.getPaymentId(),
                request
        );
    }

    @Test(priority = 3, dependsOnMethods = "updatePaymentTest")
    public void deletePaymentTest() {

        DeletePaymentRequest request = new DeletePaymentRequest();
        request.setPaymentId(Integer.parseInt(TestDataSource.getPaymentId()));
        request.setVersion(3);

        PaymentService.deletePayment(request);
        TestDataSource.clear();
    }
}
