package com.tcct.toanchuc_order_asm.repository;

import com.tcct.toanchuc_order_asm.entity.User;
import com.tcct.toanchuc_order_asm.entity.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface WishlistRepository extends JpaRepository<Wishlist, Long> {

    @Query("SELECT w FROM Wishlist w JOIN FETCH w.product WHERE w.user = :user")
    List<Wishlist> findByUser(@Param("user") User user);

    Optional<Wishlist> findByUserAndProductId(User user, Long productId);
    boolean existsByUserAndProductId(User user, Long productId);
    void deleteByUserAndProductId(User user, Long productId);
}
