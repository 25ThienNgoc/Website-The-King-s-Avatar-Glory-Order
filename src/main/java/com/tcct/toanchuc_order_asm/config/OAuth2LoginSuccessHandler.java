package com.tcct.toanchuc_order_asm.config;

import com.tcct.toanchuc_order_asm.entity.User;
import com.tcct.toanchuc_order_asm.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class OAuth2LoginSuccessHandler implements AuthenticationSuccessHandler {

    private final UserRepository userRepository;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        String email = oAuth2User.getAttribute("email");
        String name  = oAuth2User.getAttribute("name");

        // Tạo user nếu chưa tồn tại
        if (email != null && userRepository.findByEmail(email).isEmpty()) {
            User user = new User();
            // username = phần trước @ của email, đảm bảo unique
            String base = email.split("@")[0].replaceAll("[^a-zA-Z0-9]", "");
            String username = base;
            int i = 1;
            while (userRepository.findByUsername(username).isPresent()) {
                username = base + i++;
            }
            user.setUsername(username);
            user.setEmail(email);
            user.setPassword(""); // OAuth user không cần password
            user.setPhone("");
            user.setRole("USER");
            user.setEnabled(true);
            userRepository.save(user);
        }

        response.sendRedirect("/");
    }
}
