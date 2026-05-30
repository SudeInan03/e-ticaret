package com.example.ecommerce.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "addresses")
@Data
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String phone;
    private String addressLine;
    private String city;
    private String district;
    private String zipCode;

    // Kullanıcı ilişkisi artık direkt ID ile
    private Long userId;

    // Varsayılan adres bilgisi (isDefault yerine defaultAddress)
    private boolean defaultAddress = false;
}