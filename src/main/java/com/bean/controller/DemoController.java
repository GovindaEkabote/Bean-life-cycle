package com.bean.controller;

import com.bean.service.EmailService;
import com.bean.service.OrderService;
import com.bean.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * REST Controller demonstrating bean lifecycle verification at runtime
 * Allows users to check if beans are properly initialized and operational
 */
@RestController
@RequestMapping("/api")
public class DemoController {
    @Autowired
    private UserService userService;

    @Autowired
    private EmailService emailService;

    @Autowired
    private ApplicationContext applicationContext;

    /**
     * Endpoint to check if UserService is working
     * GET /api/check/user
     */
    @GetMapping("/check/user")
    public Map<String, Object> checkUserService() {
        Map<String, Object> response = new HashMap<>();

        try {
            String info = userService.getUserInfo();
            response.put("success", true);
            response.put("message", "UserService is available");
            response.put("info", info);
            response.put("instanceId", userService.getInstanceId());
            response.put("initialized", userService.isInitialized());
            response.put("emailServiceInjected", userService.getEmailService() != null);
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
        }

        return response;
    }

    /**
     * Endpoint to test EmailService
     * GET /api/email/test
     */
    @GetMapping("/email/test")
    public Map<String, Object> testEmailService() {
        Map<String, Object> response = new HashMap<>();

        try {
            String status = emailService.getStatus();
            String emailResult = emailService.sendEmail("test@example.com", "Test message from REST API");

            response.put("success", true);
            response.put("status", status);
            response.put("connected", emailService.isConnected());
            response.put("startupTime", emailService.getStartupTime());
            response.put("testResult", emailResult);
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
        }

        return response;
    }

    /**
     * Endpoint to get a new prototype OrderService instance
     * GET /api/order/new
     */
    @GetMapping("/order/new")
    public Map<String, Object> getNewOrder() {
        Map<String, Object> response = new HashMap<>();

        try {
            // Get a new prototype instance
            OrderService newOrder = applicationContext.getBean(OrderService.class);

            response.put("success", true);
            response.put("message", "New OrderService instance created");
            response.put("instanceId", newOrder.getInstanceId());
            response.put("orderData", newOrder.getOrderData());
            response.put("hasUserService", newOrder.getUserService() != null);
            response.put("note", "This is a new instance of the prototype bean");
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
        }

        return response;
    }

    /**
     * Endpoint to get status of all services
     * GET /api/check/all
     */
    @GetMapping("/check/all")
    public Map<String, Object> checkAllServices() {
        Map<String, Object> response = new HashMap<>();

        // UserService status
        Map<String, Object> userStatus = new HashMap<>();
        userStatus.put("available", true);
        userStatus.put("initialized", userService.isInitialized());
        userStatus.put("instanceId", userService.getInstanceId());
        userStatus.put("info", userService.getUserInfo());

        // EmailService status
        Map<String, Object> emailStatus = new HashMap<>();
        emailStatus.put("available", true);
        emailStatus.put("connected", emailService.isConnected());
        emailStatus.put("status", emailService.getStatus());

        // OrderService status (current instance)
        OrderService currentOrder = applicationContext.getBean(OrderService.class);
        Map<String, Object> orderStatus = new HashMap<>();
        orderStatus.put("available", true);
        orderStatus.put("scope", "prototype");
        orderStatus.put("instanceId", currentOrder.getInstanceId());
        orderStatus.put("orderData", currentOrder.getOrderData());

        response.put("userService", userStatus);
        response.put("emailService", emailStatus);
        response.put("orderService", orderStatus);
        response.put("timestamp", System.currentTimeMillis());
        response.put("message", "All services are operational ✅");

        return response;
    }

    /**
     * Endpoint to demonstrate bean scope difference
     * GET /api/demo/scopes
     */
    @GetMapping("/demo/scopes")
    public Map<String, Object> demonstrateScopes() {
        Map<String, Object> response = new HashMap<>();

        // Get multiple instances of OrderService (prototype)
        OrderService order1 = applicationContext.getBean(OrderService.class);
        OrderService order2 = applicationContext.getBean(OrderService.class);
        OrderService order3 = applicationContext.getBean(OrderService.class);

        // Get UserService (singleton) - same instance each time
        UserService user1 = applicationContext.getBean(UserService.class);
        UserService user2 = applicationContext.getBean(UserService.class);

        Map<String, Object> prototypeDemo = new HashMap<>();
        prototypeDemo.put("order1", order1.getInstanceId());
        prototypeDemo.put("order2", order2.getInstanceId());
        prototypeDemo.put("order3", order3.getInstanceId());
        prototypeDemo.put("areAllDifferent",
                !order1.getInstanceId().equals(order2.getInstanceId()) &&
                        !order2.getInstanceId().equals(order3.getInstanceId()));

        Map<String, Object> singletonDemo = new HashMap<>();
        singletonDemo.put("user1", user1.getInstanceId());
        singletonDemo.put("user2", user2.getInstanceId());
        singletonDemo.put("areSame", user1.getInstanceId().equals(user2.getInstanceId()));

        response.put("prototypeScope", prototypeDemo);
        response.put("singletonScope", singletonDemo);
        response.put("explanation",
                "Prototype beans get a new instance each time. " +
                        "Singleton beans share the same instance.");

        return response;
    }

    /**
     * Endpoint to manually process an order
     * POST /api/order/process
     */
    @PostMapping("/order/process")
    public Map<String, Object> processOrder(@RequestParam String item) {
        Map<String, Object> response = new HashMap<>();

        try {
            OrderService orderService = applicationContext.getBean(OrderService.class);
            String result = orderService.processOrder(item);

            response.put("success", true);
            response.put("message", result);
            response.put("instanceId", orderService.getInstanceId());
            response.put("item", item);
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
        }

        return response;
    }
}
