package com.example.ecommerce.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "payment_infos")
@Data
public class PaymentInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cardHolderName;
    private String cardNumber; // Gerçek projede şifrelenmeli
    private String expiryDate;
    private String cvv;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}