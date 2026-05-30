package com.example.ecommerce.service;

import com.example.ecommerce.model.Address;
import com.example.ecommerce.model.PaymentCard;
import com.example.ecommerce.repository.AddressRepository;
import com.example.ecommerce.repository.PaymentCardRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ProfileService {

    private final AddressRepository addressRepository;
    private final PaymentCardRepository paymentCardRepository;

    public ProfileService(AddressRepository addressRepository, PaymentCardRepository paymentCardRepository) {
        this.addressRepository = addressRepository;
        this.paymentCardRepository = paymentCardRepository;
    }

    // Adres işlemleri
    public List<Address> getUserAddresses(Long userId) {
        return addressRepository.findByUserId(userId);
    }

    public Address addAddress(Long userId, Address address) {
        address.setUserId(userId);
        if (address.isDefaultAddress()) {
            // Varsayılan yapılacaksa diğerlerinin default flag'ini kaldır
            addressRepository.findByUserId(userId).forEach(a -> { a.setDefaultAddress(false); addressRepository.save(a); });
        }
        return addressRepository.save(address);
    }

    public void deleteAddress(Long addressId, Long userId) {
        Address address = addressRepository.findById(addressId).orElseThrow();
        if (address.getUserId().equals(userId)) {
            addressRepository.deleteById(addressId);
        }
    }

    // Kart işlemleri
    public List<PaymentCard> getUserCards(Long userId) {
        return paymentCardRepository.findByUserId(userId);
    }

    @Transactional
    public PaymentCard addPaymentCard(Long userId, PaymentCard card) {
        card.setUserId(userId);
        // Kart numarasının son 4 hanesini sakla (güvenlik için)
        if (card.getCardNumber() != null && card.getCardNumber().length() > 4) {
            String last4 = card.getCardNumber().substring(card.getCardNumber().length() - 4);
            card.setCardNumber("**** " + last4);
        }
        if (card.isDefaultCard()) {
            paymentCardRepository.findByUserId(userId).forEach(c -> { c.setDefaultCard(false); paymentCardRepository.save(c); });
        }
        return paymentCardRepository.save(card);
    }

    public void deletePaymentCard(Long cardId, Long userId) {
        PaymentCard card = paymentCardRepository.findById(cardId).orElseThrow();
        if (card.getUserId().equals(userId)) {
            paymentCardRepository.deleteById(cardId);
        }
    }
}