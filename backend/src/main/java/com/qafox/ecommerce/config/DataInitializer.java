package com.qafox.ecommerce.config;

import com.qafox.ecommerce.entity.Category;
import com.qafox.ecommerce.entity.Product;
import com.qafox.ecommerce.entity.User;
import com.qafox.ecommerce.repository.CategoryRepository;
import com.qafox.ecommerce.repository.ProductRepository;
import com.qafox.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        initializeUsers();
        initializeCategories();
        initializeProducts();
    }
    
    private void initializeUsers() {
        if (userRepository.count() == 0) {
            // Create demo user
            User demoUser = new User();
            demoUser.setFirstName("John");
            demoUser.setLastName("Doe");
            demoUser.setEmail("demo@qafox.com");
            demoUser.setPassword(passwordEncoder.encode("demo123"));
            demoUser.setTelephone("123-456-7890");
            demoUser.setCustomerGroup(User.CustomerGroup.DEFAULT);
            demoUser.setNewsletterSubscription(true);
            userRepository.save(demoUser);
            
            // Create admin user
            User adminUser = new User();
            adminUser.setFirstName("Admin");
            adminUser.setLastName("User");
            adminUser.setEmail("admin@qafox.com");
            adminUser.setPassword(passwordEncoder.encode("admin123"));
            adminUser.setTelephone("987-654-3210");
            adminUser.setCustomerGroup(User.CustomerGroup.PREMIUM);
            adminUser.setNewsletterSubscription(true);
            userRepository.save(adminUser);
        }
    }
    
    private void initializeCategories() {
        if (categoryRepository.count() == 0) {
            // Create root categories
            Category desktops = new Category("Desktops", "Desktop computers and workstations");
            categoryRepository.save(desktops);
            
            Category laptops = new Category("Laptops & Notebooks", "Portable computers and notebooks");
            categoryRepository.save(laptops);
            
            Category components = new Category("Components", "Computer components and accessories");
            categoryRepository.save(components);
            
            Category tablets = new Category("Tablets", "Tablet computers and devices");
            categoryRepository.save(tablets);
            
            Category software = new Category("Software", "Software applications and licenses");
            categoryRepository.save(software);
            
            Category phones = new Category("Phones & PDAs", "Mobile phones and personal digital assistants");
            categoryRepository.save(phones);
            
            Category cameras = new Category("Cameras", "Digital cameras and photography equipment");
            categoryRepository.save(cameras);
            
            Category mp3Players = new Category("MP3 Players", "Portable music players and audio devices");
            categoryRepository.save(mp3Players);
            
            // Create subcategories
            Category pc = new Category("PC", "Personal computers");
            pc.setParent(desktops);
            categoryRepository.save(pc);
            
            Category mac = new Category("Mac", "Apple Macintosh computers");
            mac.setParent(desktops);
            categoryRepository.save(mac);
            
            Category macLaptops = new Category("Macs", "Apple MacBook laptops");
            macLaptops.setParent(laptops);
            categoryRepository.save(macLaptops);
            
            Category windowsLaptops = new Category("Windows", "Windows-based laptops");
            windowsLaptops.setParent(laptops);
            categoryRepository.save(windowsLaptops);
            
            Category mice = new Category("Mice and Trackballs", "Computer mice and trackballs");
            mice.setParent(components);
            categoryRepository.save(mice);
            
            Category monitors = new Category("Monitors", "Computer monitors and displays");
            monitors.setParent(components);
            categoryRepository.save(monitors);
            
            Category printers = new Category("Printers", "Printers and printing equipment");
            printers.setParent(components);
            categoryRepository.save(printers);
            
            Category scanners = new Category("Scanners", "Document and photo scanners");
            scanners.setParent(components);
            categoryRepository.save(scanners);
            
            Category webcams = new Category("Web Cameras", "Web cameras and video conferencing");
            webcams.setParent(components);
            categoryRepository.save(webcams);
        }
    }
    
    private void initializeProducts() {
        if (productRepository.count() == 0) {
            // Get categories
            Category macCategory = categoryRepository.findByName("Mac").orElse(null);
            Category phonesCategory = categoryRepository.findByName("Phones & PDAs").orElse(null);
            Category monitorsCategory = categoryRepository.findByName("Monitors").orElse(null);
            Category camerasCategory = categoryRepository.findByName("Cameras").orElse(null);
            
            // Create products
            Product macbook = new Product();
            macbook.setName("MacBook");
            macbook.setDescription("Intel Core 2 Duo processor Powered by an Intel Core 2 Duo processor at speeds up to 2.1..");
            macbook.setPrice(new BigDecimal("602.00"));
            macbook.setTaxRate(new BigDecimal("20.00"));
            macbook.setImageUrl("https://via.placeholder.com/300x200/007bff/ffffff?text=MacBook");
            macbook.setStockQuantity(10);
            macbook.setIsFeatured(true);
            macbook.setCategory(macCategory);
            productRepository.save(macbook);
            
            Product iphone = new Product();
            iphone.setName("iPhone");
            iphone.setDescription("iPhone is a revolutionary new mobile phone that allows you to make a call by simply tapping a nam..");
            iphone.setPrice(new BigDecimal("123.20"));
            iphone.setTaxRate(new BigDecimal("20.00"));
            iphone.setImageUrl("https://via.placeholder.com/300x200/28a745/ffffff?text=iPhone");
            iphone.setStockQuantity(25);
            iphone.setIsFeatured(true);
            iphone.setCategory(phonesCategory);
            productRepository.save(iphone);
            
            Product cinemaDisplay = new Product();
            cinemaDisplay.setName("Apple Cinema 30\"");
            cinemaDisplay.setDescription("The 30-inch Apple Cinema HD Display delivers an amazing 2560 x 1600 pixel resolution. Designed sp..");
            cinemaDisplay.setPrice(new BigDecimal("110.00"));
            cinemaDisplay.setOldPrice(new BigDecimal("122.00"));
            cinemaDisplay.setTaxRate(new BigDecimal("20.00"));
            cinemaDisplay.setImageUrl("https://via.placeholder.com/300x200/dc3545/ffffff?text=Apple+Cinema+30");
            cinemaDisplay.setStockQuantity(5);
            cinemaDisplay.setIsFeatured(true);
            cinemaDisplay.setCategory(monitorsCategory);
            productRepository.save(cinemaDisplay);
            
            Product canonEos = new Product();
            canonEos.setName("Canon EOS 5D");
            canonEos.setDescription("Canon's press material for the EOS 5D states that it 'defines (a) new D-SLR category', while we'r..");
            canonEos.setPrice(new BigDecimal("98.00"));
            canonEos.setOldPrice(new BigDecimal("122.00"));
            canonEos.setTaxRate(new BigDecimal("20.00"));
            canonEos.setImageUrl("https://via.placeholder.com/300x200/ffc107/000000?text=Canon+EOS+5D");
            canonEos.setStockQuantity(8);
            canonEos.setIsFeatured(true);
            canonEos.setCategory(camerasCategory);
            productRepository.save(canonEos);
        }
    }
}
