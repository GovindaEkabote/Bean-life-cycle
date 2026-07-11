package com.bean.runner;

import com.bean.service.EmailService;
import com.bean.service.OrderService;
import com.bean.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/**
 * ApplicationRunner that executes after the application starts
 * Demonstrates that all beans are fully initialized and ready
 */
@Component
public class StartupRunner implements ApplicationRunner {
    @Autowired
    private UserService userService;

    @Autowired
    private EmailService emailService;

    @Autowired
    private OrderService orderService;


    /**
     * Called after application startup when all beans are ready
     * This is the final stage of the lifecycle before the app is fully operational
     */
    @Override
    public void run(ApplicationArguments args) throws Exception {
        System.out.println("\n╔═══════════════════════════════════════════════════╗");
        System.out.println("║  🚀 APPLICATION FULLY STARTED!                   ║");
        System.out.println("║  All beans are initialized and ready to use       ║");
        System.out.println("╚═══════════════════════════════════════════════════╝\n");

        System.out.println("📊 Bean Status Check:\n");

        // Check UserService
        System.out.println("🔹 UserService:");
        System.out.println("   Status: " + userService.getUserInfo());
        System.out.println("   Instance ID: " + userService.getInstanceId());
        System.out.println("   EmailService injected: " + (userService.getEmailService() != null));

        // Check EmailService
        System.out.println("\n🔹 EmailService:");
        System.out.println("   Status: " + emailService.getStatus());
        System.out.println("   Connected: " + emailService.isConnected());
        System.out.println("   Startup Time: " + emailService.getStartupTime());

        // Check OrderService (Prototype)
        System.out.println("\n🔹 OrderService (Prototype):");
        System.out.println("   Instance ID: " + orderService.getInstanceId());
        System.out.println("   Order Data: " + orderService.getOrderData());
        System.out.println("   UserService injected: " + (orderService.getUserService() != null));

        // Demonstrate using the services
        System.out.println("\n╔═══════════════════════════════════════════════════╗");
        System.out.println("║  📋 DEMONSTRATING SERVICE FUNCTIONALITY          ║");
        System.out.println("╚═══════════════════════════════════════════════════╝\n");

        // Test UserService
        System.out.println("📧 Test: Sending email via UserService...");
        String result = userService.sendUserEmail("Hello from UserService!");
        System.out.println("   Result: " + result);

        // Test EmailService directly
        System.out.println("\n📧 Test: Sending email via EmailService...");
        String emailResult = emailService.sendEmail("admin@example.com", "Test message");
        System.out.println("   Result: " + emailResult);

        // Test OrderService
        System.out.println("\n📦 Test: Processing order...");
        String orderResult = orderService.processOrder("Laptop");
        System.out.println("   Result: " + orderResult);

        // Show prototype uniqueness
        System.out.println("\n╔═══════════════════════════════════════════════════╗");
        System.out.println("║  🔄 PROTOTYPE SCOPE DEMONSTRATION               ║");
        System.out.println("╚═══════════════════════════════════════════════════╝\n");
        System.out.println("   OrderService is a PROTOTYPE bean.");
        System.out.println("   Each request gets a new instance.");
        System.out.println("   Current instance ID: " + orderService.getInstanceId());

        System.out.println("\n✅ All services are operational!");
        System.out.println("\n💡 Try accessing REST APIs:");
        System.out.println("   http://localhost:8080/api/check/user");
        System.out.println("   http://localhost:8080/api/email/test");
        System.out.println("   http://localhost:8080/api/check/all");
        System.out.println("\n═══════════════════════════════════════════════════\n");
    }
}
