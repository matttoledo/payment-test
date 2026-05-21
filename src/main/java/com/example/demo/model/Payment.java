package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Payment {
    String id;
    Double amount;
    String currency;
    Status status;

    public String toString(){
        return new Payment(id, amount, currency, status).toString();
    }

}
