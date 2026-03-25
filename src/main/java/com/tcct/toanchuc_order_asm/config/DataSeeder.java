package com.tcct.toanchuc_order_asm.config;

import com.tcct.toanchuc_order_asm.entity.Category;
import com.tcct.toanchuc_order_asm.entity.Product;
import com.tcct.toanchuc_order_asm.entity.User;
import com.tcct.toanchuc_order_asm.repository.CategoryRepository;
import com.tcct.toanchuc_order_asm.repository.ProductRepository;
import com.tcct.toanchuc_order_asm.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        seedCategories();
        seedUsers();
        seedProducts();
    }

    private void seedCategories() {
        if (categoryRepository.count() > 0) return;
        categoryRepository.saveAll(List.of(
            new Category(null, "mockhoa",  "Móc Khóa"),
            new Category(null, "huyhieu",  "Huy Hiệu"),
            new Category(null, "standee",  "Standee"),
            new Category(null, "pola",     "Pola"),
            new Category(null, "banphim",  "Bàn Phím"),
            new Category(null, "figure",   "Figure"),
            new Category(null, "card",     "Card"),
            new Category(null, "shikishi", "Shikishi"),
            new Category(null, "ve",       "Vé")
        ));
    }

    private void seedUsers() {
        if (userRepository.count() > 0) return;

        userRepository.saveAll(List.of(
            createUser("admin", "admin123", "admin@toanchuc.com", "0123456789", "ADMIN"),
            createUser("user1", "user123", "user1@gmail.com", "0987654321", "USER")
        ));
    }

    private User createUser(String username, String rawPassword, String email, String phone, String role) {
        User u = new User();
        u.setUsername(username);
        u.setPassword(passwordEncoder.encode(rawPassword));
        u.setEmail(email);
        u.setPhone(phone);
        u.setRole(role);
        u.setEnabled(true);
        return u;
    }

    private void seedProducts() {
        if (productRepository.count() > 0) return;

        productRepository.saveAll(List.of(
            // Móc Khóa
            p("Set Móc Khóa Toàn Chức Cao Thủ", "Bộ móc khóa chủ đề Toàn Chức Cao Thủ, chất liệu acrylic cao cấp, hình ảnh sắc nét.", "/images/Key/Key1.jpg", 100000.0, 79000.0, "mockhoa", "4.8/5", 120, 35, "30.000đ"),
            p("Set Móc Khóa Toàn Chức Cao Thủ", "Bộ móc khóa chủ đề Toàn Chức Cao Thủ, chất liệu acrylic cao cấp, hình ảnh sắc nét.", "/images/Key/Key2.jpg", 100000.0, 79000.0, "mockhoa", "4.7/5", 98, 22, "30.000đ"),
            p("Set Móc Khóa Toàn Chức Cao Thủ", "Bộ móc khóa chủ đề Toàn Chức Cao Thủ, chất liệu acrylic cao cấp, hình ảnh sắc nét.", "/images/Key/Key3.jpg", 100000.0, 79000.0, "mockhoa", "4.8/5", 150, 10, "30.000đ"),
            p("Set Móc Khóa Toàn Chức Cao Thủ", "Bộ móc khóa chủ đề Toàn Chức Cao Thủ, chất liệu acrylic cao cấp, hình ảnh sắc nét.", "/images/Key/Key4.jpg", 100000.0, 79000.0, "mockhoa", "4.9/5", 200, 5, "30.000đ"),
            // Huy Hiệu
            p("Set Huy Hiệu Toàn Chức Cao Thủ", "Set huy hiệu nhân vật Toàn Chức Cao Thủ, phù hợp sưu tầm và trang trí balo, áo.", "/images/Badge/Bg1.jpg", 380000.0, 299999.0, "huyhieu", "4.9/5", 210, 12, "30.000đ"),
            p("Set Huy Hiệu Toàn Chức Cao Thủ", "Set huy hiệu nhân vật Toàn Chức Cao Thủ, phù hợp sưu tầm và trang trí balo, áo.", "/images/Badge/Bg2.jpg", 380000.0, 299999.0, "huyhieu", "4.8/5", 180, 15, "30.000đ"),
            p("Set Huy Hiệu Toàn Chức Cao Thủ", "Set huy hiệu nhân vật Toàn Chức Cao Thủ, phù hợp sưu tầm và trang trí balo, áo.", "/images/Badge/Bg5.jpg", 380000.0, 299999.0, "huyhieu", "4.7/5", 160, 20, "30.000đ"),
            // Card
            p("Set Card Toàn Chức Cao Thủ", "Set card nhân vật Toàn Chức Cao Thủ, chất liệu giấy cứng, hình ảnh sắc nét.", "/images/Card/Pc1.jpg", 70000.0, 49000.0, "card", "4.5/5", 300, 50, "20.000đ"),
            p("Set Card Toàn Chức Cao Thủ", "Set card nhân vật Toàn Chức Cao Thủ, chất liệu giấy cứng, hình ảnh sắc nét.", "/images/Card/Pc2.jpg", 70000.0, 49000.0, "card", "4.6/5", 280, 45, "20.000đ"),
            p("Set Card Toàn Chức Cao Thủ", "Set card nhân vật Toàn Chức Cao Thủ, chất liệu giấy cứng, hình ảnh sắc nét.", "/images/Card/Pc3.jpg", 70000.0, 49000.0, "card", "4.7/5", 250, 40, "20.000đ"),
            p("Set Card Toàn Chức Cao Thủ", "Set card nhân vật Toàn Chức Cao Thủ, chất liệu giấy cứng, hình ảnh sắc nét.", "/images/Card/Pc4.jpg", 70000.0, 49000.0, "card", "4.5/5", 310, 55, "20.000đ"),
            p("Set Card Toàn Chức Cao Thủ", "Set card nhân vật Toàn Chức Cao Thủ, chất liệu giấy cứng, hình ảnh sắc nét.", "/images/Card/Pc5.jpg", 70000.0, 49000.0, "card", "4.6/5", 290, 50, "20.000đ"),
            p("Set Card Toàn Chức Cao Thủ", "Set card nhân vật Toàn Chức Cao Thủ, chất liệu giấy cứng, hình ảnh sắc nét.", "/images/Card/Pc6.jpg", 70000.0, 49000.0, "card", "4.7/5", 260, 35, "20.000đ"),
            p("Set Card Toàn Chức Cao Thủ", "Set card nhân vật Toàn Chức Cao Thủ, chất liệu giấy cứng, hình ảnh sắc nét.", "/images/Card/Pc7.jpg", 70000.0, 49000.0, "card", "4.5/5", 320, 60, "20.000đ"),
            p("Set Card Toàn Chức Cao Thủ", "Set card nhân vật Toàn Chức Cao Thủ, chất liệu giấy cứng, hình ảnh sắc nét.", "/images/Card/Pc8.jpg", 70000.0, 49000.0, "card", "4.6/5", 300, 55, "20.000đ"),
            // Pola
            p("Ảnh Pola Toàn Chức Cao Thủ", "Ảnh Pola chủ đề Toàn Chức Cao Thủ, chất liệu giấy ảnh cao cấp.", "/images/Pola/Pola1.jpg", 50000.0, 35000.0, "pola", "4.5/5", 150, 25, "10.000đ"),
            p("Ảnh Pola Toàn Chức Cao Thủ", "Ảnh Pola chủ đề Toàn Chức Cao Thủ, chất liệu giấy ảnh cao cấp.", "/images/Pola/Pola2.jpg", 50000.0, 35000.0, "pola", "4.6/5", 130, 20, "10.000đ"),
            p("Ảnh Pola Toàn Chức Cao Thủ", "Ảnh Pola chủ đề Toàn Chức Cao Thủ, chất liệu giấy ảnh cao cấp.", "/images/Pola/Pola3.jpg", 50000.0, 35000.0, "pola", "4.7/5", 120, 15, "10.000đ"),
            // Bàn Phím
            p("Bàn Phím Cơ TCC Thủ", "Bàn phím cơ chủ đề Toàn Chức Cao Thủ, switch chất lượng cao.", "/images/BanPhim/Kw1.jpg", 1200000.0, 999000.0, "banphim", "4.8/5", 75, 10, "50.000đ"),
            p("Bàn Phím Cơ TCC Thủ", "Bàn phím cơ chủ đề Toàn Chức Cao Thủ, switch chất lượng cao.", "/images/BanPhim/Kw2.jpg", 1200000.0, 999000.0, "banphim", "4.9/5", 85, 8, "50.000đ"),
            // Figure
            p("Set Figure Toàn Chức Cao Thủ", "Figure nhân vật Toàn Chức Cao Thủ, chi tiết sắc nét, chất liệu nhựa cao cấp.", "/images/Fig/Fig1.jpg", 2000000.0, 1599000.0, "figure", "4.9/5", 60, 5, "70.000đ"),
            p("Set Figure Toàn Chức Cao Thủ", "Figure nhân vật Toàn Chức Cao Thủ, chi tiết sắc nét, chất liệu nhựa cao cấp.", "/images/Fig/Fig2.jpg", 2000000.0, 1599000.0, "figure", "4.8/5", 55, 4, "70.000đ"),
            // Shikishi
            p("Set Shikishi Toàn Chức Cao Thủ", "Shikishi chủ đề Toàn Chức Cao Thủ, tranh vẽ tay trên giấy truyền thống.", "/images/Sks/Sks1.jpg", 150000.0, 129000.0, "shikishi", "4.7/5", 110, 20, "15.000đ"),
            p("Set Shikishi Toàn Chức Cao Thủ", "Shikishi chủ đề Toàn Chức Cao Thủ, tranh vẽ tay trên giấy truyền thống.", "/images/Sks/Sks2.jpg", 150000.0, 129000.0, "shikishi", "4.8/5", 120, 18, "15.000đ"),
            p("Set Shikishi Toàn Chức Cao Thủ", "Shikishi chủ đề Toàn Chức Cao Thủ, tranh vẽ tay trên giấy truyền thống.", "/images/Sks/Sks3.jpg", 150000.0, 129000.0, "shikishi", "4.6/5", 100, 25, "15.000đ"),
            p("Set Shikishi Toàn Chức Cao Thủ", "Shikishi chủ đề Toàn Chức Cao Thủ, tranh vẽ tay trên giấy truyền thống.", "/images/Sks/Sks4.jpg", 150000.0, 129000.0, "shikishi", "4.7/5", 115, 22, "15.000đ"),
            p("Set Shikishi Toàn Chức Cao Thủ", "Shikishi chủ đề Toàn Chức Cao Thủ, tranh vẽ tay trên giấy truyền thống.", "/images/Sks/Sks5.jpg", 150000.0, 129000.0, "shikishi", "4.8/5", 130, 16, "15.000đ"),
            // Vé
            p("Set Vé Toàn Chức Cao Thủ", "Vé sự kiện Toàn Chức Cao Thủ, số lượng giới hạn.", "/images/Ve/Ve1.jpg", 150000.0, 99000.0, "ve", "4.8/5", 90, 10, "10.000đ"),
            p("Set Vé Toàn Chức Cao Thủ", "Vé sự kiện Toàn Chức Cao Thủ, số lượng giới hạn.", "/images/Ve/Ve2.jpg", 150000.0, 99000.0, "ve", "4.9/5", 110, 8, "10.000đ"),
            // Standee
            p("Set Standee Toàn Chức Cao Thủ", "Standee acrylic nhân vật Toàn Chức Cao Thủ, in sắc nét, đứng vững.", "/images/Std/Std1.jpg", 380000.0, 299000.0, "standee", "4.8/5", 95, 18, "30.000đ"),
            p("Set Standee Toàn Chức Cao Thủ", "Standee acrylic nhân vật Toàn Chức Cao Thủ, in sắc nét, đứng vững.", "/images/Std/Std2.jpg", 380000.0, 299000.0, "standee", "4.7/5", 88, 14, "30.000đ"),
            p("Set Standee Toàn Chức Cao Thủ", "Standee acrylic nhân vật Toàn Chức Cao Thủ, in sắc nét, đứng vững.", "/images/Std/Std3.jpg", 380000.0, 299000.0, "standee", "4.9/5", 102, 20, "30.000đ"),
            p("Set Standee Toàn Chức Cao Thủ", "Standee acrylic nhân vật Toàn Chức Cao Thủ, in sắc nét, đứng vững.", "/images/Std/Std4.jpg", 380000.0, 299000.0, "standee", "4.6/5", 76, 12, "30.000đ")
        ));
    }

    private Product p(String name, String desc, String img, Double priceOld, Double priceNew,
                      String category, String rating, int sold, int stock, String ship) {
        Product product = new Product();
        product.setName(name);
        product.setDescription(desc);
        product.setImage(img);
        product.setPriceOld(priceOld);
        product.setPriceNew(priceNew);
        product.setCategory(category);
        product.setRating(rating);
        product.setSold(sold);
        product.setStock(stock);
        product.setShip(ship);
        return product;
    }
}
