package com.example.paymentservice.payment.service;


import com.example.paymentservice.payment.dto.PaymentDTO;
import com.example.paymentservice.payment.entity.PaymentEntity;
import com.example.paymentservice.payment.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class PaymentServiceImpl implements PaymentService {


    private final PaymentRepository paymentRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Override
    public void makePayment(PaymentDTO paymentDTO) {
        PaymentEntity paymentEntity = new PaymentEntity();
        paymentEntity.setBookingId(paymentDTO.getBookingId());
        paymentEntity.setUserId(paymentDTO.getUserId());
        paymentEntity.setAmount(paymentDTO.getAmount());
        paymentEntity.setPaymentStatus("SUCCESS");
        paymentEntity.setPaymentDate(new Date());
        paymentRepository.save(paymentEntity);
    }
}
