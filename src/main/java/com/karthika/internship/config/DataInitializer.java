package com.karthika.internship.config;

import com.karthika.internship.model.AppUser;
import com.karthika.internship.repository.AppUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private AppUserRepository userRepo;
    @Autowired private PasswordEncoder   encoder;

    @Override
    public void run(String... args) {
        if (userRepo.findByUsername("admin").isEmpty()) {
            userRepo.save(new AppUser("admin", encoder.encode("admin123"), "ROLE_ADMIN"));
            System.out.println("==> Admin created  : username=admin   password=admin123");
        }
        if (userRepo.findByUsername("user").isEmpty()) {
            userRepo.save(new AppUser("user",  encoder.encode("user123"),  "ROLE_USER"));
            System.out.println("==> User  created  : username=user    password=user123");
        }
    }
}
