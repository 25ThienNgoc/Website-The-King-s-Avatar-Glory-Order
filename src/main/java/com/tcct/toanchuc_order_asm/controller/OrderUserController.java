package com.tcct.toanchuc_order_asm.controller;

import com.tcct.toanchuc_order_asm.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderUserController {

    private final OrderService orderService;

    @GetMapping
    public String myOrders(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        model.addAttribute("orders", orderService.getOrdersByUsername(userDetails.getUsername()));
        return "my-orders";
    }

    @GetMapping("/success")
    public String success() {
        return "order-success";
    }
}
