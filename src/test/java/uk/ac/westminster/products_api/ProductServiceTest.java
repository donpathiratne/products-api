
package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;

    // Constructor injection
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Get all products
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Add a new product
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    // Get a product by ID
    public Optional<Product> getProductById(Long id) {
        return repository.findById(id);
    }

    // Delete a product by ID
    public void deleteProduct(Long id) {

        repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        repository.delete(id);
    }

    // Find products by name
    public List<Product> findByName(String name) {
        return repository.findAll()
                .stream()
                .filter(product -> product.getName().contains(name))
                .toList();
    }

    // Get all product summaries
    public List<String> getAllSummaries() {

        return repository.findAll()
                .stream()
                .map(Product::getSummary)
                .toList();
    }
}
