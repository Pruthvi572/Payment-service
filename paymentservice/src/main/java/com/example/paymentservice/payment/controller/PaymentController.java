package com.example.paymentservice.payment.controller;

import com.example.paymentservice.payment.dto.PaymentDTO;
import com.example.paymentservice.payment.service.PaymentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import static com.example.paymentservice.constants.EndpointConstants.PAYMENT;

@RestController
@Slf4j
public class PaymentController {


    private final PaymentService paymentService;

    @Autowired
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }


    @PostMapping(PAYMENT)
    public ResponseEntity<String> makePayment(@RequestBody PaymentDTO paymentDTO) {
        log.info("saving payment Details");
        try {
            paymentService.makePayment(paymentDTO);
            return new ResponseEntity<>("Payment Successful", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }
}
