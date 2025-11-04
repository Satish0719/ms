package com.book.book_ms.controller;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class PaymentController {
	
	@GetMapping("/payment")
	public List<String> getPaymentMethodName() {
		return List.of("paypal", "Stripe","razorpay");
	}
	

}
