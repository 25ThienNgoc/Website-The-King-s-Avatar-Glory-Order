package com.tcct.toanchuc_order_asm.service;

import com.tcct.toanchuc_order_asm.entity.Order;
import com.tcct.toanchuc_order_asm.entity.OrderItem;
import com.tcct.toanchuc_order_asm.entity.Product;
import com.tcct.toanchuc_order_asm.entity.User;
import com.tcct.toanchuc_order_asm.repository.OrderRepository;
import com.tcct.toanchuc_order_asm.repository.ProductRepository;
import com.tcct.toanchuc_order_asm.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    /** Tạo đơn hàng mua ngay 1 sản phẩm */
    @Transactional
    public Order placeOrder(String username, Long productId, int quantity,
                            String receiverName, String receiverPhone,
                            String shippingAddress, String paymentMethod) {
        User user = userRepository.findByUsername(username).orElseThrow();
        Product product = productRepository.findById(productId).orElseThrow();

        OrderItem item = new OrderItem();
        item.setProduct(product);
        item.setQuantity(quantity);
        item.setPrice(product.getPriceNew());

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PENDING");
        order.setReceiverName(receiverName);
        order.setReceiverPhone(receiverPhone);
        order.setShippingAddress(shippingAddress);
        order.setPaymentMethod(paymentMethod);
        order.setTotalAmount(product.getPriceNew() * quantity);
        item.setOrder(order);
        order.setOrderItems(List.of(item));

        // Giảm stock
        product.setStock(Math.max(0, product.getStock() - quantity));
        product.setSold(product.getSold() + quantity);
        productRepository.save(product);

        return orderRepository.save(order);
    }

    public List<Order> getOrdersByUser(User user) {
        return orderRepository.findByUser(user);
    }

    @Transactional(readOnly = true)
    public List<Order> getOrdersByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(orderRepository::findByUser)
                .orElse(List.of());
    }

    @Transactional(readOnly = true)
    public List<Order> getAllOrders() {
        return orderRepository.findAllWithItems();
    }

    @Transactional(readOnly = true)
    public Optional<Order> getById(Long id) {
        return orderRepository.findByIdWithItems(id);
    }

    @Transactional
    public void updateStatus(Long orderId, String status) {
        orderRepository.findById(orderId).ifPresent(o -> {
            o.setStatus(status);
            orderRepository.save(o);
        });
    }

    // Thống kê
    public Double getTotalRevenue() {
        Double r = orderRepository.sumRevenue();
        return r != null ? r : 0.0;
    }

    public Double getRevenueByMonth(int month, int year) {
        Double r = orderRepository.sumRevenueByMonth(month, year);
        return r != null ? r : 0.0;
    }

    public long countByStatus(String status) {
        Long c = orderRepository.countByStatus(status);
        return c != null ? c : 0L;
    }

    public long countAll() {
        return orderRepository.count();
    }
}
