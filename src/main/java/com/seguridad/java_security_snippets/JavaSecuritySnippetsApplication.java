package com.seguridad.java_security_snippets;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class JavaSecuritySnippetsApplication {

    public static void main(String[] args) {
        SpringApplication.run(JavaSecuritySnippetsApplication.class, args);
    }

    @Bean
    public CommandLineRunner run() {
        return args -> {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            String rawPassword = "PasswordSegura123";
            
            // Generar Hash
            String hashedPassword = encoder.encode(rawPassword);
            
            System.out.println("\n--- Laboratorio de Hashing ---");
            System.out.println("Password Original: " + rawPassword);
            System.out.println("Hash Generado (BCrypt): " + hashedPassword);
            System.out.println("------------------------------\n");
        };
    }
}