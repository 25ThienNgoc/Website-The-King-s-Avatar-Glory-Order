package com.tcct.toanchuc_order_asm.service;

import com.tcct.toanchuc_order_asm.entity.Product;
import com.tcct.toanchuc_order_asm.entity.User;
import com.tcct.toanchuc_order_asm.entity.Wishlist;
import com.tcct.toanchuc_order_asm.repository.ProductRepository;
import com.tcct.toanchuc_order_asm.repository.UserRepository;
import com.tcct.toanchuc_order_asm.repository.WishlistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WishlistService {
    private final WishlistRepository wishlistRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Transactional(readOnly = true)
    public List<Wishlist> getByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(wishlistRepository::findByUser)
                .orElse(List.of());
    }

    public boolean isWishlisted(String username, Long productId) {
        return userRepository.findByUsername(username)
                .map(u -> wishlistRepository.existsByUserAndProductId(u, productId))
                .orElse(false);
    }

    @Transactional
    public boolean toggle(String username, Long productId) {
        User user = userRepository.findByUsername(username).orElseThrow();
        if (wishlistRepository.existsByUserAndProductId(user, productId)) {
            wishlistRepository.deleteByUserAndProductId(user, productId);
            return false; // removed
        } else {
            Product product = productRepository.findById(productId).orElseThrow();
            Wishlist w = new Wishlist();
            w.setUser(user);
            w.setProduct(product);
            wishlistRepository.save(w);
            return true; // added
        }
    }
}
