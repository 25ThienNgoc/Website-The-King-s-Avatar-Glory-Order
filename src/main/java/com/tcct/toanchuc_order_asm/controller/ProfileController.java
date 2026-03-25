package com.tcct.toanchuc_order_asm.controller;

import com.tcct.toanchuc_order_asm.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final UserService userService;

    @GetMapping
    public String profile(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        userService.findByUsername(userDetails.getUsername())
                .ifPresent(u -> model.addAttribute("user", u));
        return "profile";
    }

    @PostMapping("/update")
    public String update(@AuthenticationPrincipal UserDetails userDetails,
                         @RequestParam String email,
                         @RequestParam String phone,
                         @RequestParam(required = false) String newPassword,
                         RedirectAttributes ra) {
        userService.updateProfile(userDetails.getUsername(), email, phone, newPassword);
        ra.addFlashAttribute("success", "Cập nhật thông tin thành công!");
        return "redirect:/profile";
    }
}
