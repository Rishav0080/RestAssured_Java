package Pojo;

public class DeletePaymentRequest {
    private int paymentId;
    private int version;

    public int getPaymentId(){
        return paymentId;
    }

    public void setPaymentId(int paymentId){
        this.paymentId=paymentId;
    }

    public int getVersion(){
        return version;
    }

    public void setVersion(int version){
        this.version=version;
    }
}
