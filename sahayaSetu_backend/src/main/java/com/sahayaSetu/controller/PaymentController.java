package com.sahayaSetu.controller;

import java.util.Map;

import org.json.JSONObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "http://localhost:3000") // React URL
public class PaymentController {

    // 🔐 PUT YOUR NEW REGENERATED TEST KEYS
    private static final String KEY_ID = "rzp_test_S8vY8Zt6Se2aKP";
    private static final String KEY_SECRET = "lM34y6JRAEXjN4uoq76IkjZ6";

    @PostMapping("/create-order")
    public ResponseEntity<String> createOrder(@RequestBody Map<String, Object> data)
            throws RazorpayException {

        // 1️⃣ Get amount from frontend
        int amount = Integer.parseInt(data.get("amount").toString());

        // 2️⃣ Create Razorpay client
        RazorpayClient client = new RazorpayClient(KEY_ID, KEY_SECRET);

        // 3️⃣ Create order object
        JSONObject options = new JSONObject();
        options.put("amount", amount * 100); // rupees → paise
        options.put("currency", "INR");
        options.put("receipt", "donation_receipt_001");

        // 4️⃣ Create order in Razorpay
        Order order = client.orders.create(options);

        // 5️⃣ Send order back to frontend
        return ResponseEntity.ok(order.toString());
    }
}
