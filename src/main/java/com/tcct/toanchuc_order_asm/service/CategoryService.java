package com.tcct.toanchuc_order_asm.service;

import com.tcct.toanchuc_order_asm.entity.Category;
import com.tcct.toanchuc_order_asm.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public List<Category> getAll() { return categoryRepository.findAll(); }
    public Optional<Category> getById(Long id) { return categoryRepository.findById(id); }
    public Optional<Category> getByCode(String code) { return categoryRepository.findByCode(code); }
    public Category save(Category c) { return categoryRepository.save(c); }
    public void delete(Long id) { categoryRepository.deleteById(id); }
    public boolean existsByCode(String code) { return categoryRepository.existsByCode(code); }
}
