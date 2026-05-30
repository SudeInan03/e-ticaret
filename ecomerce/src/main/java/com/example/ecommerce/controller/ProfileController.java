package com.example.ecommerce.controller;

import com.example.ecommerce.model.Address;
import com.example.ecommerce.model.PaymentCard;
import com.example.ecommerce.service.ProfileService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "*")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    // Adresler
    @GetMapping("/{userId}/addresses")
    public List<Address> getAddresses(@PathVariable Long userId) {
        return profileService.getUserAddresses(userId);
    }

    @PostMapping("/{userId}/addresses")
    public Address addAddress(@PathVariable Long userId, @RequestBody Address address) {
        return profileService.addAddress(userId, address);
    }

    @DeleteMapping("/addresses/{addressId}")
    public void deleteAddress(@PathVariable Long addressId, @RequestParam Long userId) {
        profileService.deleteAddress(addressId, userId);
    }

    // Kartlar
    @GetMapping("/{userId}/cards")
    public List<PaymentCard> getCards(@PathVariable Long userId) {
        return profileService.getUserCards(userId);
    }

    @PostMapping("/{userId}/cards")
    public PaymentCard addCard(@PathVariable Long userId, @RequestBody PaymentCard card) {
        return profileService.addPaymentCard(userId, card);
    }

    @DeleteMapping("/cards/{cardId}")
    public void deleteCard(@PathVariable Long cardId, @RequestParam Long userId) {
        profileService.deletePaymentCard(cardId, userId);
    }
}