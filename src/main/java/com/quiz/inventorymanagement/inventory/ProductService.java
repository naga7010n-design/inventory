package com.quiz.inventorymanagement.inventory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    public Product getProductById(int id) {
        return productRepository.findById((long) id)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + id));
    }

    public Product updateProduct(int id, Product updatedProduct) {
        Product existing = getProductById(id);
        existing.setName(updatedProduct.getName());
        existing.setCategory(updatedProduct.getCategory());
        existing.setPurchasePrice(updatedProduct.getPurchasePrice());
        existing.setSellingPrice(updatedProduct.getSellingPrice());
        existing.setQuantity(updatedProduct.getQuantity());
        existing.setPrice(updatedProduct.getPrice());
        return productRepository.save(existing);
    }

    public void deleteProduct(int id) {
        Product product = getProductById(id);
        productRepository.delete(product);
    }

    public List<Product> searchProduct(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    public Page<Product> getProductsWithPagination(Pageable pageable) {
        return productRepository.findAll(pageable);
    }
    public Product updateStock(int id, int quantity) {
        Product product = getProductById(id);
        product.setQuantity(product.getQuantity() - quantity);
        return productRepository.save(product);
    }
    public Product restockProduct(int id, int amount) {
        Product product = getProductById(id);
        product.setQuantity(product.getQuantity() + amount);
        return productRepository.save(product);
    }

    public double profit(int id) {
        Product product = getProductById(id);
        return (product.getSellingPrice() - product.getPurchasePrice()) * product.getQuantity();
    }
}
