package com.wanderway;

import com.wanderway.models.Hotel;
import com.wanderway.models.User;
import com.wanderway.repositories.HotelRepository;
import com.wanderway.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class WanderWayApplication {

    public static void main(String[] args) {
        SpringApplication.run(WanderWayApplication.class, args);
    }

//    @Bean
//    CommandLineRunner init(UserRepository userRepository, PasswordEncoder passwordEncoder) {
//        return args -> {
//            if (userRepository.findByEmail("admin@gmail.com").isEmpty()) {
//                User admin = new User();
//                admin.setName("Admin");
//                admin.setEmail("admin@gmail.com");
//                admin.setPassword(passwordEncoder.encode("admin123"));
//                admin.setRole("ROLE_ADMIN");
//                userRepository.save(admin);
//                System.out.println("Admin user created);
//            } else {
//                System.out.println("Admin already exists in DB, skipping creation.");
//            }
//        };
//    }


}
