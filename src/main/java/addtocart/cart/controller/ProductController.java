package addtocart.cart.controller;

import addtocart.cart.model.Product;
import addtocart.cart.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;
@RestController
@RequestMapping("/api/products")
@CrossOrigin

public class ProductController {

    private final ProductService productService;
    public ProductController(ProductService productService) { this.productService = productService; }


    // Example form-data request: name, description, price, image
    @PostMapping
    public ResponseEntity<Product> createProduct(
            @RequestParam String name,
            @RequestParam(required = false) String description,
            @RequestParam BigDecimal price,
            @RequestParam(required = false) MultipartFile image) throws Exception {
        Product p = productService.saveProduct(name, description, price, image);
        return ResponseEntity.ok(p);
    }


    @GetMapping
    public List<Product> getAll() { return productService.findAll(); }


    @GetMapping("/{id}")
    public ResponseEntity<Product> getOne(@PathVariable Long id) {
        return productService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
