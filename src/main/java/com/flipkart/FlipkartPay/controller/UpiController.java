package com.flipkart.FlipkartPay.controller;

import com.flipkart.FlipkartPay.DTO.BankRequest;
import com.flipkart.FlipkartPay.DTO.PaymentRequest;
import com.flipkart.FlipkartPay.DTO.UserRequest;
import com.flipkart.FlipkartPay.entity.Bank;
import com.flipkart.FlipkartPay.service.BankService;
import com.flipkart.FlipkartPay.service.PaymentService;
import com.flipkart.FlipkartPay.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/upi")
@RequiredArgsConstructor
public class UpiController {

    private final BankService bankService;
    private final UserService userService;
    private final PaymentService paymentService;

    @PostMapping("/bank/register")
    public ResponseEntity<String> registerBank(@RequestBody BankRequest request) {
        bankService.registerBank(request.getName());
        return ResponseEntity.ok("Bank Registered Successfully");
    }

//    @@GetMapping("/bank/all")
//    public ResponseEntity<List<Bank>> getAllBanks() {
//        return ResponseEntity.ok(bankService.getAllBanks());
//    }
    @PostMapping("/user/onboard")
    public ResponseEntity<String> onboardUser(@RequestBody UserRequest request) {
        userService.onboardUser(request.getName(), request.getPhone());
        return ResponseEntity.ok("User Onboarded Successfully");
    }

    @PostMapping("/payment/send")
    public ResponseEntity<String> sendMoney(@RequestBody PaymentRequest request) {
        paymentService.makePayment(
                request.getSender(),
                request.getReceiver(),
                request.getAmount()
        );
        return ResponseEntity.ok("Payment Successful");
    }
}
