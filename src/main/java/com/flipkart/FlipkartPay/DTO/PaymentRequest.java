package com.flipkart.FlipkartPay.DTO;
import lombok.Data;

@Data
public class PaymentRequest {

    private String sender;


    private String receiver;


    private double amount;
}
