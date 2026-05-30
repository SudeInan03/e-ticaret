package com.example.ecommerce.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "payment_cards")
@Data
public class PaymentCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String cardHolderName;
    private String cardNumber;     // Gerçek projede şifrelenmeli, burada demo amaçlı son 4 haneyi gösteririz
    private String expiryMonth;
    private String expiryYear;
    private String cvv;            // Demo, gerçekte asla saklanmaz

    // İsim çakışmasını önlemek için defaultCard
    private boolean defaultCard = false;
}