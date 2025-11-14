package com.packt.cardatabase;

import com.packt.cardatabase.domain.AppUser;
import com.packt.cardatabase.domain.AppUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// УДАЛЕНО: EnableJpaRepositories / EntityScan
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class CardatabaseApplication {

    public static void main(String[] args) {
        SpringApplication.run(CardatabaseApplication.class, args);
    }


    @Bean
    @Profile("!test")
    CommandLineRunner seed(AppUserRepository users, PasswordEncoder encoder) {
        return args -> {
            if (users.findByUsername("user").isEmpty()) {
                users.save(new AppUser("user", encoder.encode("user123"), "USER"));
            }
            if (users.findByUsername("admin").isEmpty()) {
                users.save(new AppUser("admin", encoder.encode("admin123"), "ADMIN"));
            }
        };
    }

}
