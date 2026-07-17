package com.example.ecommerce;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @GetMapping
    public List<Product> list() {
        return Arrays.asList(
            new Product(1L, "Widget A", 9.99),
            new Product(2L, "Widget B", 19.99)
        );
    }
}
