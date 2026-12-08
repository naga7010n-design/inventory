package com.quiz.inventorymanagement.inventory;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.mail.SimpleMailMessage;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class StockCheckJob implements Job {

    private final ProductRepository productRepository;
    private final JavaMailSender mailSender;
    public StockCheckJob(ProductRepository productRepository, JavaMailSender mailSender) {
        this.productRepository = productRepository;
        this.mailSender = mailSender;
    }

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        System.out.println("--- Quartz Inventory Scan Started ---");
        List<Product> outOfStockProducts = productRepository.findByQuantity(0);
        if (!outOfStockProducts.isEmpty()) {
            for (Product product : outOfStockProducts) {
                sendOutOfStockEmail(product);}}
        System.out.println("--- Quartz Inventory Scan Completed ---");
    }
    private void  sendOutOfStockEmail(Product product) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo("ad                                  min-email@example.com");
            message.setSubject("CRITICAL ALERT: Out of Stock - " + product.getName());
            message.setText("Inventory system warning:" + "Product Name: " + product.getName() + "\n" + "Product ID: " + product.getId()  + "This product quantity is zero. Please restock immediately.");
            mailSender.send(message);

            System.out.printf("Notification sent for product :", product.getName());}
        catch (Exception e) {System.err.printf("Failed to send email alert for ", product.getName(), e.getMessage());
         }
    }
}