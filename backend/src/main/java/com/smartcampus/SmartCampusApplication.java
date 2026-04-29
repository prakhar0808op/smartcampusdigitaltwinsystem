package com.smartcampus;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SmartCampusApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmartCampusApplication.class, args);
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║   Smart Campus Digital Twin — Phase 3       ║");
        System.out.println("║   Backend Started on Port 8080               ║");
        System.out.println("║   Team #JAVA-IV-T 237                        ║");
        System.out.println("╚══════════════════════════════════════════════╝");
    }
}
