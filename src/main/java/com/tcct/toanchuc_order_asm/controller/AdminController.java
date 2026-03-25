package com.tcct.toanchuc_order_asm.controller;

import com.tcct.toanchuc_order_asm.entity.Category;
import com.tcct.toanchuc_order_asm.entity.Product;
import com.tcct.toanchuc_order_asm.entity.User;
import com.tcct.toanchuc_order_asm.repository.UserRepository;
import com.tcct.toanchuc_order_asm.service.CategoryService;
import com.tcct.toanchuc_order_asm.service.OrderService;
import com.tcct.toanchuc_order_asm.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final ProductService productService;
    private final OrderService orderService;
    private final CategoryService categoryService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // ===== DASHBOARD =====
    @GetMapping({"", "/"})
    public String dashboard(Model model) {
        int month = LocalDate.now().getMonthValue();
        int year  = LocalDate.now().getYear();
        model.addAttribute("totalProducts", productService.getAllProducts().size());
        model.addAttribute("totalOrders",   orderService.countAll());
        model.addAttribute("totalUsers",    userRepository.count());
        model.addAttribute("totalRevenue",  orderService.getTotalRevenue());
        model.addAttribute("monthRevenue",  orderService.getRevenueByMonth(month, year));
        model.addAttribute("pendingOrders", orderService.countByStatus("PENDING"));
        model.addAttribute("recentOrders",  orderService.getAllOrders().stream().limit(5).toList());
        return "admin/dashboard";
    }

    // ===== PRODUCTS =====
    @GetMapping("/products")
    public String products(@RequestParam(required = false) String category, Model model) {
        var products = (category != null && !category.isBlank())
                ? productService.getProductsByCategory(category)
                : productService.getAllProducts();
        model.addAttribute("products", products);
        model.addAttribute("categories", categoryService.getAll());
        model.addAttribute("selectedCategory", category);
        return "admin/products";
    }

    @GetMapping("/products/new")
    public String newProductForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.getAll());
        return "admin/product-form";
    }

    @GetMapping("/products/edit/{id}")
    public String editProductForm(@PathVariable Long id, Model model) {
        productService.getProductById(id).ifPresent(p -> model.addAttribute("product", p));
        model.addAttribute("categories", categoryService.getAll());
        return "admin/product-form";
    }

    @PostMapping("/products/save")
    public String saveProduct(@ModelAttribute Product product, RedirectAttributes ra) {
        productService.saveProduct(product);
        ra.addFlashAttribute("success", "Lưu sản phẩm thành công!");
        return "redirect:/admin/products";
    }

    @PostMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id, RedirectAttributes ra) {
        productService.deleteById(id);
        ra.addFlashAttribute("success", "Đã xóa sản phẩm!");
        return "redirect:/admin/products";
    }

    // ===== CATEGORIES =====
    @GetMapping("/categories")
    public String categories(Model model) {
        model.addAttribute("categories", categoryService.getAll());
        model.addAttribute("newCategory", new Category());
        return "admin/categories";
    }

    @PostMapping("/categories/save")
    public String saveCategory(@ModelAttribute Category category, RedirectAttributes ra) {
        if (category.getId() == null && categoryService.existsByCode(category.getCode())) {
            ra.addFlashAttribute("error", "Mã loại đã tồn tại!");
        } else {
            categoryService.save(category);
            ra.addFlashAttribute("success", "Lưu loại sản phẩm thành công!");
        }
        return "redirect:/admin/categories";
    }

    @PostMapping("/categories/delete/{id}")
    public String deleteCategory(@PathVariable Long id, RedirectAttributes ra) {
        categoryService.delete(id);
        ra.addFlashAttribute("success", "Đã xóa loại sản phẩm!");
        return "redirect:/admin/categories";
    }

    // ===== ORDERS =====
    @GetMapping("/orders")
    public String orders(@RequestParam(required = false) String status, Model model) {
        var orders = (status != null && !status.isBlank())
                ? orderService.getAllOrders().stream().filter(o -> o.getStatus().equals(status)).toList()
                : orderService.getAllOrders();
        model.addAttribute("orders", orders);
        model.addAttribute("selectedStatus", status);
        return "admin/orders";
    }

    @GetMapping("/orders/{id}")
    public String orderDetail(@PathVariable Long id, Model model) {
        orderService.getById(id).ifPresent(o -> model.addAttribute("order", o));
        return "admin/order-detail";
    }

    @PostMapping("/orders/{id}/status")
    public String updateOrderStatus(@PathVariable Long id, @RequestParam String status, RedirectAttributes ra) {
        orderService.updateStatus(id, status);
        ra.addFlashAttribute("success", "Cập nhật trạng thái đơn hàng thành công!");
        return "redirect:/admin/orders/" + id;
    }

    // ===== USERS =====
    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "admin/users";
    }

    @PostMapping("/users/{id}/toggle")
    public String toggleUser(@PathVariable Long id, RedirectAttributes ra) {
        userRepository.findById(id).ifPresent(u -> {
            u.setEnabled(!u.getEnabled());
            userRepository.save(u);
        });
        ra.addFlashAttribute("success", "Cập nhật trạng thái người dùng!");
        return "redirect:/admin/users";
    }

    @PostMapping("/users/{id}/role")
    public String changeRole(@PathVariable Long id, @RequestParam String role, RedirectAttributes ra) {
        userRepository.findById(id).ifPresent(u -> {
            u.setRole(role);
            userRepository.save(u);
        });
        ra.addFlashAttribute("success", "Đã đổi quyền người dùng!");
        return "redirect:/admin/users";
    }

    // ===== STATISTICS =====
    @GetMapping("/stats")
    public String stats(@RequestParam(required = false, defaultValue = "0") int month,
                        @RequestParam(required = false, defaultValue = "0") int year,
                        Model model) {
        if (month == 0) month = LocalDate.now().getMonthValue();
        if (year  == 0) year  = LocalDate.now().getYear();
        model.addAttribute("totalRevenue",   orderService.getTotalRevenue());
        model.addAttribute("monthRevenue",   orderService.getRevenueByMonth(month, year));
        model.addAttribute("totalOrders",    orderService.countAll());
        model.addAttribute("pendingOrders",  orderService.countByStatus("PENDING"));
        model.addAttribute("completedOrders",orderService.countByStatus("COMPLETED"));
        model.addAttribute("cancelledOrders",orderService.countByStatus("CANCELLED"));
        model.addAttribute("month", month);
        model.addAttribute("year",  year);
        return "admin/stats";
    }
}
