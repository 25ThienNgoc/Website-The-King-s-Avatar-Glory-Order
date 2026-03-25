package com.tcct.toanchuc_order_asm.controller;

import com.tcct.toanchuc_order_asm.service.OrderService;
import com.tcct.toanchuc_order_asm.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/checkout")
@RequiredArgsConstructor
public class CheckoutController {

    private final ProductService productService;
    private final OrderService orderService;

    @GetMapping("/buy/{id}")
    public String buyNow(@PathVariable Long id, Model model) {
        productService.getProductById(id).ifPresent(p -> model.addAttribute("product", p));
        return "checkout";
    }

    @PostMapping("/buy/{id}")
    public String confirmOrder(@PathVariable Long id,
                               @RequestParam int quantity,
                               @RequestParam String receiverName,
                               @RequestParam String receiverPhone,
                               @RequestParam String shippingAddress,
                               @RequestParam String paymentMethod,
                               @AuthenticationPrincipal UserDetails userDetails,
                               RedirectAttributes ra) {
        var order = orderService.placeOrder(
                userDetails.getUsername(), id, quantity,
                receiverName, receiverPhone, shippingAddress, paymentMethod);
        ra.addFlashAttribute("orderId", order.getId());
        return "redirect:/orders/success";
    }
}
