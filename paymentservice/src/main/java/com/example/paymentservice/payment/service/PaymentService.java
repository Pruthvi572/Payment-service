package com.example.paymentservice.payment.service;

import com.example.paymentservice.payment.dto.PaymentDTO;

public interface PaymentService {


    void makePayment(PaymentDTO paymentDTO);
}
