package com.example.demo.service;

import com.example.demo.model.Payment;
import com.example.demo.model.Status;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;


@AllArgsConstructor
@Service
public class PaymentProcessor {

    Set<Payment> payments;


    public void createPayment(Payment payment){
        if (payment != null){
            payments.add(payment);
        }

    }

    public Set<Payment> getAllPayments(Status status){
        if(status == null) {
          return payments;
        }
        return payments.stream()
                .filter(payment -> payment.getStatus().equals(status))
                .collect(Collectors.toSet());
    }

    public Integer getTotalNumberOfPayments(){
        if(payments == null){
            return 0;
        }
        return payments.size();
    }

    public Double getAmountOfSuccessfullPayments(){
        Set<Payment> paymentSet = payments.stream()
                .filter(payment -> payment.getStatus().equals(Status.SUCCESS))
                .collect(Collectors.toSet());

        Double result = 0.0;

        for (var payment : paymentSet){
            if(payment != null)
                result = result + payment.getAmount();
        }

        return result;
    }

    public Double getAverageOfAmountOfSuccessfulPayment(){
        return getAmountOfSuccessfullPayments()/payments.size();
    }

    public Set<Payment> getPaymentsSet(){
        return payments;
    }
}
