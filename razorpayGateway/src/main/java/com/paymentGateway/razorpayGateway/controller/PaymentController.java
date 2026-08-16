package com.paymentGateway.razorpayGateway.controller;

import com.paymentGateway.razorpayGateway.service.RazorPayService;
import com.razorpay.RazorpayException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class PaymentController {


    private RazorPayService paymentService;

    public PaymentController(RazorPayService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/create-order")
    public ResponseEntity<String> createOrder(@RequestBody Map<String, Object> data) {
        try {
            double amount = Double.parseDouble(data.get("amount").toString());
            String currency = data.get("currency").toString();
            String receipt = data.get("receipt").toString();

            String orderResponse = paymentService.createOrder(amount, currency, receipt);
            return ResponseEntity.ok(orderResponse);
        } catch (RazorpayException | NullPointerException e) {
            return ResponseEntity.badRequest().body("Error creating order: " + e.getMessage());
        }
    }

    @PostMapping("/verify-signature")
    public ResponseEntity<String> verifySignature(@RequestBody Map<String, String> data) {
        boolean isValid = paymentService.verifySignature(data);
        if (isValid) {
            return ResponseEntity.ok("{\"status\":\"success\"}");
        } else {
            return ResponseEntity.badRequest().body("{\"status\":\"failed\",\"message\":\"Invalid signature\"}");
        }
    }
}
