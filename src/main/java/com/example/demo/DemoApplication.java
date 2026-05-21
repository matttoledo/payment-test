package com.example.demo;

import com.example.demo.model.Payment;
import com.example.demo.model.Status;
import com.example.demo.service.PaymentProcessor;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Set;

@SpringBootApplication
public class DemoApplication {

    @Autowired
    private static PaymentProcessor paymentProcessor;

    public static void main(String[] args) {

        Payment payment1 = new Payment("1", 50.00, "USD", Status.SUCCESS);
        Payment payment2 = new Payment("2", 30.00, "USD", Status.FAILED);
        Payment payment3 = new Payment("3", 70.00, "USD", Status.PENDING);
        Payment payment4 = new Payment("4", 60.00, "USD", Status.SUCCESS);

        Set<Payment> paymentSet = Set.of(payment1,payment2,payment3,payment4);


        paymentProcessor.createPayment(payment1);
        System.out.println(paymentProcessor.getPaymentsSet());
	}

}
