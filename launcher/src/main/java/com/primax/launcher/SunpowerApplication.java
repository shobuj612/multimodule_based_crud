package com.primax.launcher;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
        "com.primax.common",
        "com.primax.hospital",
        "com.primax.hotel"
})
@EntityScan({
        "com.primax.hospital.entity",   // Add hospital entity package
        "com.primax.common.entity",
        "com.primax.hotel.entity"
})
@EnableJpaRepositories(basePackages = {
        "com.primax.hospital.repository",
        "com.primax.hotel.repository"
})
public class SunpowerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SunpowerApplication.class, args);
    }

}
