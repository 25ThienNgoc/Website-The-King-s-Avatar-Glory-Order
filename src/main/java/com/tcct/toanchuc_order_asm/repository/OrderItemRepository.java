package com.tcct.toanchuc_order_asm.repository;

import com.tcct.toanchuc_order_asm.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
