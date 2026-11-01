package uk.ac.westminster.products_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productservice;

    /*
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
            return new Product(id, "Laptop", 999.99);
    }
     */

    @GetMapping()
    public List<Product> getAllProducts(){
        return productservice.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id){
        return productservice.getProductById(id).orElse(null);
    }

    // Temporary fix: Product is abstract, so we use a concrete subclass.
    @PostMapping()
    public Product addProduct(@RequestBody DigitalProduct product){
        return productservice.addProduct(product);
    }

    @DeleteMapping("/{id}")
    public void  deleteProduct(@PathVariable Long id){
        productservice.deleteProduct(id);
    }

    @GetMapping("/search")
    public List<Product> searchProduct(@RequestParam String name){
        return productservice.findByName(name);
    }

    @GetMapping("/summaries")
    public List<String> getAllSummaries() {
        return productservice.getAllSummaries();
    }


}