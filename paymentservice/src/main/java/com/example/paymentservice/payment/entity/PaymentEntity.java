package com.example.paymentservice.payment.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "payments")
public class PaymentEntity implements Serializable {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "paymentid", length = 255)
    private String paymentId;

    @Column(name = "bookingid", length = 255, nullable = false)
    private String bookingId;

    @Column(name = "userid", length = 255, nullable = false)
    private String userId;

    @Column(name = "amount")
    private double amount;

    @Column(name = "paymentstatus", length = 100)
    private String paymentStatus;

    @Column(name = "paymentdate")
    private Date paymentDate;
}
