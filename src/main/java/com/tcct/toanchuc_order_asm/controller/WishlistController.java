package com.tcct.toanchuc_order_asm.controller;

import com.tcct.toanchuc_order_asm.service.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
@RequestMapping("/wishlist")
@RequiredArgsConstructor
public class WishlistController {

    private final WishlistService wishlistService;

    @GetMapping
    public String wishlist(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        model.addAttribute("items", wishlistService.getByUsername(userDetails.getUsername()));
        return "wishlist";
    }

    @PostMapping("/toggle/{productId}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> toggle(@PathVariable Long productId,
                                                       @AuthenticationPrincipal UserDetails userDetails) {
        boolean added = wishlistService.toggle(userDetails.getUsername(), productId);
        return ResponseEntity.ok(Map.of("added", added));
    }
}
