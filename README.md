# Spring Bean Lifecycle Demo

A comprehensive Spring Boot application demonstrating the complete lifecycle of Spring beans with practical examples and clear console output. Perfect for beginners learning Spring Framework!


## 📋 Overview

This project demonstrates the complete Spring Bean Lifecycle through practical examples, including:

- **Bean Creation & Instantiation**
- **Dependency Injection** (Constructor, Field, Setter)
- **Lifecycle Annotations** (`@PostConstruct`, `@PreDestroy`)
- **Bean Scopes** (Singleton vs Prototype)
- **Container Startup Order**
- **REST API Endpoints** for runtime verification
- **Custom init/destroy methods**
- **Implementing InitializingBean & DisposableBean**

## 🎯 Key Features

- ✅ **Console Logging**: Clear step-by-step lifecycle output
- ✅ **Multiple Bean Examples**: UserService, EmailService, OrderService
- ✅ **Scope Demonstration**: Singleton and Prototype beans
- ✅ **REST APIs**: Verify bean behavior at runtime
- ✅ **Well-Commented Code**: Perfect for learning
- ✅ **Maven Project**: Easy to build and run

## 🛠️ Technology Stack

- Java 17+
- Spring Boot 3.1.5
- Spring Framework 6.x
- Maven
- REST API

## 📁 Project Structure

```
spring-bean-lifecycle-demo/
│
├── src/main/java/com/example/lifecycle/
│   ├── BeanLifecycleApplication.java   # Main application entry point
│   ├── config/
│   │   └── AppConfig.java              # Bean configurations & custom init/destroy
│   ├── service/
│   │   ├── UserService.java            # Service with @PostConstruct/@PreDestroy
│   │   ├── EmailService.java           # Implements InitializingBean/DisposableBean
│   │   └── OrderService.java           # Prototype scope demonstration
│   ├── runner/
│   │   └── StartupRunner.java          # Runs on application startup
│   └── controller/
│       └── DemoController.java         # REST endpoints to verify beans
│
├── src/main/resources/
│   └── application.properties          # Application configuration
│
├── README.md                           # This file
├── pom.xml                             # Maven dependencies
└── .gitignore                          # Git ignore file
```

## 🔄 Bean Lifecycle Stages Demonstrated

| Step | Stage | Description |
|------|-------|-------------|
| 1 | Constructor | Bean instance is created |
| 2 | Dependency Injection | Dependencies are injected (@Autowired) |
| 3 | @PostConstruct | Custom initialization after DI |
| 4 | InitializingBean | afterPropertiesSet() called |
| 5 | Custom Init Method | initMethod from @Bean configuration |
| 6 | Bean Ready | Bean is fully initialized and available |
| 7 | @PreDestroy | Called before bean destruction |
| 8 | DisposableBean | destroy() called |
| 9 | Custom Destroy | destroyMethod from @Bean configuration |
| 10 | Garbage Collected | Bean is destroyed and cleaned up |

## 📊 Console Output Example

When you run the application, you'll see comprehensive output:

```
╔═══════════════════════════════════════════════════╗
║         🌱 SPRING BEAN LIFECYCLE DEMO             ║
║         Starting Spring IoC Container...           ║
╚═══════════════════════════════════════════════════╝

┌─────────────────────────────────────────────────┐
│ 🔨 [STEP 1] Constructor: UserService             │
│    Instance ID: a1b2c3d4                          │
│    Class: UserService                             │
└─────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────┐
│ 🔨 [STEP 1] Constructor: EmailService            │
│    SMTP Config: smtp.example.com:587              │
└─────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────┐
│ ⚡ [STEP 3] @PostConstruct: UserService           │
│    Instance ID: a1b2c3d4                          │
│    Performing initialization...                   │
│    ✅ Initialization complete!                    │
└─────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────┐
│ ⚡ [STEP 3] @PostConstruct: EmailService          │
│    Performing post-construct initialization...    │
│    ✅ Connected to: smtp.example.com:587          │
│    Started at: 2024-01-15T10:30:45.123            │
└─────────────────────────────────────────────────┘

╔═══════════════════════════════════════════════════╗
║        🚀 APPLICATION FULLY STARTED!               ║
║   All beans are initialized and ready to use        ║
╚═══════════════════════════════════════════════════╝
```

## 🎯 REST API Endpoints

After starting the application, you can verify bean behavior using these endpoints:

### Check Services

```bash
# Check if UserService is available
GET http://localhost:8080/api/check/user

# Test EmailService functionality
GET http://localhost:8080/api/email/test

# Get a new OrderService instance (prototype)
GET http://localhost:8080/api/order/new

# Check all services status
GET http://localhost:8080/api/check/all

# Demonstrate bean scopes
GET http://localhost:8080/api/demo/scopes

# Process an order (creates new prototype instance)
POST http://localhost:8080/api/order/process?item=Laptop
```

### Sample API Response

```json
{
    "userService": {
        "available": true,
        "initialized": true,
        "instanceId": "a1b2c3d4",
        "info": "✅ UserService is ready! (ID: a1b2c3d4) User initialized at: 2024-01-15T10:30:45"
    },
    "emailService": {
        "available": true,
        "connected": true,
        "status": "EmailService [smtp.example.com:587] - 🟢 Connected"
    },
    "orderService": {
        "available": true,
        "scope": "prototype",
        "instanceId": "e5f6g7h8",
        "orderData": "Order #e5f6g7h8 created at: 1705321845123"
    },
    "message": "All services are operational ✅"
}
```

## 🔧 How to Run

### Prerequisites

- JDK 17 or higher
- Maven 3.6+
- Your favorite IDE (IntelliJ IDEA, Eclipse, VS Code)

### Steps

**1. Clone the repository**

```bash
git clone https://github.com/yourusername/spring-bean-lifecycle-demo.git
cd spring-bean-lifecycle-demo
```

**2. Build the project**

```bash
mvn clean install
```

**3. Run the application**

```bash
mvn spring-boot:run
```

**4. Access the application**

- Console output shows lifecycle steps
- REST APIs available at: `http://localhost:8080`
- Actuator endpoints: `http://localhost:8080/actuator`

### Running from IDE

1. Open the project in your IDE
2. Navigate to `BeanLifecycleApplication.java`
3. Right-click and select "Run" or "Debug"

## 📖 Key Concepts Explained

### 1. @PostConstruct

```java
@Service
public class UserService {
    @PostConstruct
    public void init() {
        // Called after dependency injection is complete
        // Perfect for initialization logic
    }
}
```

### 2. @PreDestroy

```java
@Service
public class UserService {
    @PreDestroy
    public void cleanup() {
        // Called before bean destruction
        // Perfect for resource cleanup
    }
}
```

### 3. Bean Scopes

**Singleton (Default)**

```java
@Service  // Singleton scope by default
public class UserService {
    // One instance per Spring container
}
```

**Prototype**

```java
@Service
@Scope("prototype")
public class OrderService {
    // New instance each time requested
}
```

### 4. Dependency Injection Approaches

**Constructor Injection (Recommended)**

```java
@Service
public class UserService {
    private final EmailService emailService;

    public UserService(EmailService emailService) {
        this.emailService = emailService;
    }
}
```

**Field Injection**

```java
@Service
public class UserService {
    @Autowired
    private EmailService emailService;
}
```

**Setter Injection**

```java
@Service
public class UserService {
    private EmailService emailService;

    @Autowired
    public void setEmailService(EmailService emailService) {
        this.emailService = emailService;
    }
}
```

### 5. Custom Init/Destroy Methods

```java
@Configuration
public class AppConfig {
    @Bean(initMethod = "customInit", destroyMethod = "customDestroy")
    public EmailService emailService() {
        return new EmailService();
    }
}
```

## 🎓 Learning Points

### Execution Order

```
1. Constructor
2. @Autowired injection
3. @PostConstruct
4. afterPropertiesSet() (InitializingBean)
5. custom init-method
6. Bean is ready for use
7. @PreDestroy
8. destroy() (DisposableBean)
9. custom destroy-method
10. Bean garbage collected
```

### Important Notes

- **Prototype Beans**: Spring does NOT call `@PreDestroy` automatically
- **Circular Dependencies**: Use `@Lazy` to break cycles
- **Lazy Initialization**: Use `@Lazy` to defer bean creation
- **Bean Lifecycle**: Annotations and interfaces provide different levels of control

## 🐛 Troubleshooting

### Common Issues

**Issue: Beans not being created**

```bash
# Check component scanning
@SpringBootApplication(scanBasePackages = "com.example.lifecycle")
```

**Issue: @PostConstruct not called**

```bash
# Ensure using Spring 5+ or Spring Boot 2+
# Check bean is actually created
```

**Issue: Prototype beans not working**

```bash
# Use @Lookup or ApplicationContext
# Remember: prototype beans don't get all lifecycle callbacks
```

## 📚 Additional Resources

- [Spring Framework Documentation](https://docs.spring.io/spring-framework/reference/)
- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Bean Lifecycle in Spring](https://docs.spring.io/spring-framework/reference/core/beans/factory-nature.html)
- [Spring Bean Scopes](https://docs.spring.io/spring-framework/reference/core/beans/factory-scopes.html)

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👤 Author

**Your Name**

- GitHub: [@yourusername](https://github.com/yourusername)
- LinkedIn: [Your LinkedIn](https://linkedin.com/in/yourusername)

## 🙏 Acknowledgments

- Spring Framework Team
- All contributors and users of this project
- The amazing Java/Spring community

<div align="center">
<sub>Built with ❤️ for the Spring Community</sub>
</div>

---

## 🚀 Quick Start

To get started immediately:

```bash
# Clone the repository
git clone https://github.com/yourusername/spring-bean-lifecycle-demo.git

# Build and run
cd spring-bean-lifecycle-demo
mvn clean spring-boot:run

# Test the APIs in another terminal
curl http://localhost:8080/api/check/all
```

The complete project is ready! Each file is thoroughly commented to help understand the Spring Bean Lifecycle concepts. The console output clearly shows each stage of the lifecycle, making it an excellent learning tool.
