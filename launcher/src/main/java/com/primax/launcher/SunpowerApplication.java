package com.primax.launcher;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan({"com.primax.sunpower.entity", "com.primax.hotel.entity"})
public class SunpowerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SunpowerApplication.class, args);
    }

}
