package com.tcct.toanchuc_order_asm.controller;

import com.tcct.toanchuc_order_asm.service.ProductService;
import com.tcct.toanchuc_order_asm.service.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    private final WishlistService wishlistService;

    @GetMapping
    public String listProducts(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String sort,
            Model model) {
        var products = productService.getFiltered(category, minPrice, maxPrice, sort);
        model.addAttribute("products", products);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);
        model.addAttribute("sort", sort);
        return "products";
    }

    @GetMapping("/{id}")
    public String productDetail(@PathVariable Long id,
                                @AuthenticationPrincipal UserDetails userDetails,
                                Model model) {
        productService.getProductById(id).ifPresent(p -> model.addAttribute("product", p));
        if (userDetails != null) {
            model.addAttribute("wishlisted", wishlistService.isWishlisted(userDetails.getUsername(), id));
        } else {
            model.addAttribute("wishlisted", false);
        }
        return "product-detail";
    }

    @GetMapping("/search")
    public String searchProducts(@RequestParam String keyword, Model model) {
        model.addAttribute("products", productService.searchProducts(keyword));
        return "products";
    }
}
