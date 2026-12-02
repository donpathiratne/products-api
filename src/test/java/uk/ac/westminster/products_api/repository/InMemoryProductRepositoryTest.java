
package uk.ac.westminster.products_api.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.Product;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository();
    }

    // Test 1: Saving a product with a null ID
    @Test
    void shouldAssignIdWhenSavingNewProduct() {

        // Arrange
        Product ebook = new DigitalProduct(
                null, "Course notes", 4.99, "/dl/2", 1.1
        );

        // Act
        Product savedProduct = repository.save(ebook);

        // Assert
        assertNotNull(savedProduct.getId());
    }

    // Test 2: Finding a product that does not exist
    @Test
    void shouldReturnEmptyWhenProductDoesNotExist() {

        // Act
        Optional<Product> result = repository.findById(999L);

        // Assert
        assertTrue(result.isEmpty());
    }

    // Test 3: Deleting a saved product
    @Test
    void shouldDeleteSavedProduct() {

        // Arrange
        Product ebook = new DigitalProduct(
                null, "Course notes", 4.99, "/dl/2", 1.1
        );

        Product savedProduct = repository.save(ebook);
        Long savedId = savedProduct.getId();

        // Act
        repository.delete(savedId);

        // Assert
        assertTrue(repository.findById(savedId).isEmpty());
    }
}
