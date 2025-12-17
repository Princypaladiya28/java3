package com.example.Sale_Campion_Management;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling   // ⭐ Scheduler enable કરવા માટે
@SpringBootApplication
public class SaleCampionManagementApplication {
	public static void main(String[] args) {
		SpringApplication.run(SaleCampionManagementApplication.class, args);
	}
}
