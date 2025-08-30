package addtocart.cart.service;



import addtocart.cart.model.Product;
import addtocart.cart.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;


@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final String uploadDir = "uploads";


    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
        File d = new File(uploadDir);
        if (!d.exists()) d.mkdirs();
    }


    public Product saveProduct(String name, String description, BigDecimal price, MultipartFile image) throws IOException {
        String filename = null;
        if (image != null && !image.isEmpty()) {
            filename = System.currentTimeMillis() + "_" + image.getOriginalFilename().replaceAll("\\s+", "_");
            Path target = Paths.get(uploadDir).resolve(filename);
            Files.copy(image.getInputStream(), target);
        }
        Product p = new Product(name, description, price, filename);
        return productRepository.save(p);
    }


    public Optional<Product> findById(Long id) { return productRepository.findById(id); }
    public List<Product> findAll() { return productRepository.findAll(); }


}


