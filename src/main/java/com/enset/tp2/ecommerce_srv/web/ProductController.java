package com.enset.tp2.ecommerce_srv.web;

import com.enset.tp2.ecommerce_srv.entities.Product;
import com.enset.tp2.ecommerce_srv.repositories.ProductRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;


    @GetMapping({"/", "/products"})
    public String listProducts(Model model,
                               @RequestParam(defaultValue = "0") int page,
                               @RequestParam(defaultValue = "5") int size,
                               @RequestParam(defaultValue = "") String keyword) {
        Page<Product> pageProducts = keyword.isBlank() ?
                productRepository.findAll(PageRequest.of(page, size, Sort.by("id").descending())) :
                productRepository.findByNameContainingIgnoreCase(keyword,
                        PageRequest.of(page, size, Sort.by("id").descending()));

        model.addAttribute("pageProducts", pageProducts);
        model.addAttribute("currentPage", page);
        model.addAttribute("keyword", keyword);
        return "products";
    }

    @GetMapping("/products/delete")
    public String delete(@RequestParam Long id,
                         @RequestParam(defaultValue = "0") int page,
                         @RequestParam(defaultValue = "") String keyword) {
        productRepository.deleteById(id);
        return "redirect:/products?page=" + page + "&keyword=" + keyword;
    }

    @GetMapping("/products/new")
    public String formProduct(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("mode", "create");
        return "product-form";
    }

    @PostMapping("/products/save")
    public String save(@Valid Product product, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("mode", product.getId() == null ? "create" : "edit");
            return "product-form";
        }
        productRepository.save(product);
        return "redirect:/products";
    }

    @GetMapping("/products/edit")
    public String edit(@RequestParam Long id, Model model) {
        Product p = productRepository.findById(id).orElseThrow();
        model.addAttribute("product", p);
        model.addAttribute("mode", "edit");
        return "product-form";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }
}
