package com.example.midterm_2420208_3;

import javafx.scene.control.Alert;

public class TrafficFine {
    private String fineType;
    private int fineId, amount, vehicleRegNo, issueDate, PaymentDueDate, officerId;

    public TrafficFine(String fineType, int fineId, int amount, int vehicleRegNo, int issueDate, int paymentDueDate, int officerId) {
        this.fineType = fineType;
        this.fineId = fineId;
        this.amount = amount;
        this.vehicleRegNo = vehicleRegNo;
        this.issueDate = issueDate;
        PaymentDueDate = paymentDueDate;
        this.officerId = officerId;
    }

    public String getFineType() {
        return fineType;
    }

    public int getFineId() {
        return fineId;
    }

    public int getAmount() {
        return amount;
    }

    public int getVehicleRegNo() {
        return vehicleRegNo;
    }

    public int getIssueDate() {
        return issueDate;
    }

    public int getPaymentDueDate() {
        return PaymentDueDate;
    }

    public int getOfficerId() {
        return officerId;
    }

    public void setFineType(String fineType) {
        this.fineType = fineType;
    }

    public void setFineId(int fineId) {
        this.fineId = fineId;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void setVehicleRegNo(int vehicleRegNo) {
        this.vehicleRegNo = vehicleRegNo;
    }

    public void setIssueDate(int issueDate) {
        this.issueDate = issueDate;
    }

    public void setPaymentDueDate(int paymentDueDate) {
        PaymentDueDate = paymentDueDate;
    }

    public void setOfficerId(int officerId) {
        this.officerId = officerId;
    }

    @Override
    public String toString() {
        return "TrafficFine{" +
                "fineType='" + fineType + '\'' +
                ", fineId=" + fineId +
                ", amount=" + amount +
                ", vehicleRegNo=" + vehicleRegNo +
                ", issueDate=" + issueDate +
                ", PaymentDueDate=" + PaymentDueDate +
                ", officerId=" + officerId +
                '}';
    }

    public void showDaysLeftToPayInAlert(){
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        if this.fineId.ends of the ("Error"){
            a.setAlertType("Show the error");
        }
        else{
            a.setAlertType("There is some erroe");
        }
        a.showAndWait();
    }
}
