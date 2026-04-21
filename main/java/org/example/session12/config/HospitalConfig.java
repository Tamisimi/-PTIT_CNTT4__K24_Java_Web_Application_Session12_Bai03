package org.example.session12.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class HospitalConfig implements CommandLineRunner {

    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hospitalHotline;

    @Value("${hospital.db.ip:127.0.0.1}")
    private String databaseIp;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n=====================================");
        System.out.println("Hospital Configuration Loaded Successfully!");
        System.out.println("Tên bệnh viện     : " + hospitalName);
        System.out.println("Hotline           : " + hospitalHotline);
        System.out.println("Database IP       : " + databaseIp);
        System.out.println("=====================================\n");
    }
}