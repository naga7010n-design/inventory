package com.quiz.inventorymanagement.inventory;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;

    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product addProduct(@Valid @RequestBody Product product) {
        return service.addProduct(product);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable int id) {
        return service.getProductById(id);
    }

    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable int id,
            @Valid @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable int id) {
        service.deleteProduct(id);
    }

    @GetMapping("/search")
    public List<Product> searchProduct(@RequestParam String name) {
        return service.searchProduct(name);
    }

    @GetMapping("/page")
    public Page<Product> getProductsWithPagination(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return service.getProductsWithPagination(pageable);
    }
    @PutMapping("/{id}/sell")
    public Product sellProduct(@PathVariable int id, @RequestParam int quantity) {
        return service.updateStock(id, quantity);
    }
    @PutMapping("/{id}/restock")
    public Product restockProduct(@PathVariable int id, @RequestParam int amount) {
        return service.restockProduct(id, amount);
    }
    @GetMapping("/profit/{id}")
    public double profit(@PathVariable int id) {
        return service.profit(id);
    }
}
