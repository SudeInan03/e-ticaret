package com.example.ecommerce.service;

import com.example.ecommerce.model.Order;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    // YENİ: Ödeme bilgileriyle sipariş oluşturma
    public String createOrder(Long userId, Long productId, int quantity,
                              String shippingAddress, String cardNumber) {
        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            return "Hata: Ürün bulunamadı!";
        }
        if (product.getStock() < quantity) {
            return "Hata: Yetersiz stok! Mevcut stok: " + product.getStock();
        }

        product.setStock(product.getStock() - quantity);
        productRepository.save(product);

        Order order = new Order();
        order.setUserId(userId);
        order.setProductId(productId);
        order.setQuantity(quantity);
        order.setTotalPrice(product.getPrice() * quantity);
        order.setOrderDate(LocalDateTime.now());
        order.setShippingAddress(shippingAddress);
        // Kart numarasının son 4 hanesini sakla
        String lastFour = cardNumber.length() >= 4 ? cardNumber.substring(cardNumber.length() - 4) : "****";
        order.setCardLastFour(lastFour);

        orderRepository.save(order);
        return "Sipariş başarıyla oluşturuldu! Toplam Tutar: " + order.getTotalPrice() + " TL";
    }

    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}