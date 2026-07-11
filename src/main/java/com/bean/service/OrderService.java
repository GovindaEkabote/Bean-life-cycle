package com.bean.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * Prototype-scoped service demonstrating lifecycle for non-singleton beans
 * Each time this bean is requested, a new instance is created
 */
@Service("orderService")
@Scope("prototype")
public class OrderService {
    private final String instanceId;
    private String orderData;

    @Autowired(required = false)  // Optional dependency
    private UserService userService;

    /**
     * Constructor - Called each time a new instance is created
     */
    public OrderService() {
        this.instanceId = UUID.randomUUID().toString().substring(0, 8);
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  🔨 [PROTOTYPE] Constructor: OrderService     │");
        System.out.println("│  Instance ID: " + instanceId);
        System.out.println("│  Note: This is a PROTOYPE bean                │");
        System.out.println("└─────────────────────────────────────────────────┘");
    }

    /**
     * @PostConstruct - Called after each prototype instance is created
     * Important: For prototype beans, @PreDestroy is NOT called automatically
     * You need to manually destroy them if needed
     */
    @PostConstruct
    public void init() {
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  ⚡ [PROTOTYPE] @PostConstruct: OrderService  │");
        System.out.println("│  Instance ID: " + instanceId);
        System.out.println("│  Initializing prototype instance...            │");

        this.orderData = "Order #" + instanceId + " created at: " + System.currentTimeMillis();

        System.out.println("│  ✅ Order ready: " + orderData);
        System.out.println("│  Has UserService? " + (userService != null ? "✅ Yes" : "❌ No"));
        System.out.println("└─────────────────────────────────────────────────┘");
    }

    /**
     * @PreDestroy - For prototype beans, this may not be called by Spring
     * You need to manage cleanup manually
     */
    @PreDestroy
    public void cleanup() {
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("│  🗑️ [PROTOTYPE] @PreDestroy: OrderService    │");
        System.out.println("│  Instance ID: " + instanceId);
        System.out.println("│  ⚠️ Note: For prototype beans, Spring DOES NOT");
        System.out.println("│  automatically call @PreDestroy!              │");
        System.out.println("│  You must call cleanup manually if needed.    │");
        System.out.println("└─────────────────────────────────────────────────┘");
    }

    /**
     * Business method
     */
    public String processOrder(String item) {
        return String.format("📦 Order %s processed for item: %s (Instance: %s)",
                orderData, item, instanceId);
    }

    public String getInstanceId() {
        return instanceId;
    }

    public String getOrderData() {
        return orderData;
    }

    public UserService getUserService() {
        return userService;
    }
}
