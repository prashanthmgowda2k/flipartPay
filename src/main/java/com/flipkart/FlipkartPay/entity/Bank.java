package com.flipkart.FlipkartPay.entity;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Bank {
    private String name;
    private boolean isUp;
}

