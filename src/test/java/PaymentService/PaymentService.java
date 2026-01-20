package PaymentService;

import Constants.EndPoints;
import Pojo.*;
import Specs.SpecFactory;

import static io.restassured.RestAssured.given;

public class PaymentService {

    public static RegisterPaymentResponse registerPayment(RegisterPaymentRequest request) {

        return given()
                .spec(SpecFactory.requestSpec())
                .body(request)
                .when()
                .post(EndPoints.REGISTER_PAYMENT)
                .then()
                .statusCode(200)
                .extract()
                .as(RegisterPaymentResponse.class);
    }

    public static void updatePayment(String paymentId, UpdatePaymentRequest request) {

        given()
                .spec(SpecFactory.requestSpec())
                .pathParam("paymentId", paymentId)
                .body(request)
                .when()
                .put(EndPoints.UPDATE_PAYMENT)
                .then()
                .statusCode(200);
    }

    public static void deletePayment(DeletePaymentRequest request) {

        given()
                .spec(SpecFactory.requestSpec())
                .body(request)
                .when()
                .delete(EndPoints.DELETE_PAYMENT)
                .then()
                .statusCode(200);
    }
}
