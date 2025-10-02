package vn.iotstar;

import vn.iotstar.entity.User;
import vn.iotstar.repo.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Bt10Application {

    public static void main(String[] args) {
        SpringApplication.run(Bt10Application.class, args);
    }

    // Seed user mẫu để đăng nhập nhanh
    @Bean
    CommandLineRunner seed(UserRepository userRepo) {
        return args -> {
            if (userRepo.findByEmailAndPassword("admin@shop.com","123").isEmpty()) {
                User a = new User();
                a.setEmail("admin@shop.com");
                a.setPassword("123"); // demo: plain
                a.setRole("ADMIN");
                a.setFullName("Admin");
                a.setEnabled(true);
                userRepo.save(a);
            }
            if (userRepo.findByEmailAndPassword("user@shop.com","123").isEmpty()) {
                User u = new User();
                u.setEmail("user@shop.com");
                u.setPassword("123");
                u.setRole("USER");
                u.setFullName("User 1");
                u.setEnabled(true);
                userRepo.save(u);
            }
        };
    }
}
