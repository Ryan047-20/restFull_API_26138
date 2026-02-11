package com.example.question4_product_api.Controller;

import com.example.question4_product_api.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final List<Product> products = new ArrayList<>();

    // Sample data (10 products)
    public ProductController() {
        products.add(new Product(1L, "IPhone 13", "Latest Apple iPhone", 999.99, "Electronics", 50, "Apple"));
        products.add(new Product(2L, "Samsung Galaxy S21", "Flagship Samsung phone", 799.99, "Electronics", 30, "Samsung"));
        products.add(new Product(3L, "Sony WH-1000XM4", "Noise-cancelling headphones", 349.99, "Audio", 20, "Sony"));
        products.add(new Product(4L, "Dell XPS 13", "High-end laptop", 1199.99, "Computers", 15, "Dell"));
        products.add(new Product(5L, "Nike Air Max", "Popular running shoes", 149.99, "Footwear", 100, "Nike"));
        products.add(new Product(6L, "Adidas Ultraboost", "Comfortable running shoes", 179.99, "Footwear", 80, "Adidas"));
        products.add(new Product(7L, "Apple Watch Series 6", "Smartwatch from Apple", 399.99, "Wearables", 25, "Apple"));
        products.add(new Product(8L, "Google Pixel 5", "Google's flagship phone", 699.99, "Electronics", 40, "Google"));
        products.add(new Product(9L, "Bose QuietComfort 35 II", "Noise-cancelling headphones", 299.99, "Audio", 10, "Bose"));
        products.add(new Product(10L, "HP Spectre x360", "Convertible laptop", 1299.99, "Computers", 5, "HP"));    

    }
    // Helper: find product by ID
    private Product findById(Long productId) {
        for (Product p : products) {
            if (p.getProductId().equals(productId)) {
                return p;
            }
        }
        return null;
    }

    // 1) GET /api/products (optional pagination: ?page=1&limit=5)
    @GetMapping
    public List<Product> getAllProducts(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit
    ) {
        if (page == null || limit == null || limit <= 0 || page <= 0) {
            return products; // no pagination
        }

        int startIndex = (page - 1) * limit;
        int endIndex = Math.min(startIndex + limit, products.size());

        if (startIndex >= products.size()) {
            return new ArrayList<>(); // page too high -> empty list
        }

        return products.subList(startIndex, endIndex);
    }

    // 2) GET /api/products/{productId}
    @GetMapping("/{productId}")
    public ResponseEntity<Product> getProductDetails(@PathVariable Long productId) {
        Product p = findById(productId);
        if (p == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(p);
    }

    // 3) GET /api/products/category/{category}
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                result.add(p);
            }
        }
        return result;
    }

    // 4) GET /api/products/brand/{brand}
    @GetMapping("/brand/{brand}")
    public List<Product> getByBrand(@PathVariable String brand) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getBrand().equalsIgnoreCase(brand)) {
                result.add(p);
            }
        }
        return result;
    }

    // 5) GET /api/products/search?keyword={keyword}
    @GetMapping("/search")
    public List<Product> search(@RequestParam String keyword) {
        List<Product> result = new ArrayList<>();
        String key = keyword.toLowerCase();

        for (Product p : products) {
            String name = p.getName() == null ? "" : p.getName().toLowerCase();
            String desc = p.getDescription() == null ? "" : p.getDescription().toLowerCase();

            if (name.contains(key) || desc.contains(key)) {
                result.add(p);
            }
        }
        return result;
    }

    // 6) GET /api/products/price-range?min={min}&max={max}
    @GetMapping("/price-range")
    public List<Product> getByPriceRange(@RequestParam Double min, @RequestParam Double max) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getPrice() >= min && p.getPrice() <= max) {
                result.add(p);
            }
        }
        return result;
    }

    // 7) GET /api/products/in-stock (stockQuantity > 0)
    @GetMapping("/in-stock")
    public List<Product> getInStock() {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getStockQuantity() > 0) {
                result.add(p);
            }
        }
        return result;
    }

    // 8) POST /api/products
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        products.add(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    // 9) PUT /api/products/{productId}
    @PutMapping("/{productId}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long productId, @RequestBody Product updated) {
        Product existing = findById(productId);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setPrice(updated.getPrice());
        existing.setCategory(updated.getCategory());
        existing.setStockQuantity(updated.getStockQuantity());
        existing.setBrand(updated.getBrand());

        return ResponseEntity.ok(existing);
    }

    // 10) PATCH /api/products/{productId}/stock?quantity={quantity}
    @PatchMapping("/{productId}/stock")
    public ResponseEntity<Product> updateStock(@PathVariable Long productId, @RequestParam int quantity) {
        Product existing = findById(productId);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        existing.setStockQuantity(quantity);
        return ResponseEntity.ok(existing);
    }

    // 11) DELETE /api/products/{productId}
    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long productId) {
        Product existing = findById(productId);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        products.remove(existing);
        return ResponseEntity.noContent().build();
    }
}

