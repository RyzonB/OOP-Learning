package uk.ac.westminster.products_api;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class ProductController {

    private final ProductService productservice;

    public ProductController(ProductService productservice) {
        this.productservice = productservice;
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productservice.getAllProducts();
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productservice.getProductById(id).orElse(null);
    }

    // Temporary fix: Product is now abstract, so Jackson cannot build one from JSON - accept a concrete DigitalProduct instead.
    @PostMapping("/products")
    public Product addProduct(@RequestBody DigitalProduct product) {
        return productservice.addProduct(product);
    }

    @GetMapping("/products/summaries")
    public List<String> getSummaries() {
        return productservice.getAllSummaries();
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct (@PathVariable Long id){
        productservice.deleteProduct(id);
    }

    @GetMapping("/products/search")
    public List<Product> search (@RequestParam String name){
        return productservice.findByName(name);
    }
}

