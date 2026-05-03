package com.namegenerator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NamegeneratorApplication {

    static {
        // Load OpenCV native library
        nu.pattern.OpenCV.loadLocally();
    }

    public static void main(String[] args) {
        SpringApplication.run(NamegeneratorApplication.class, args);
    }
}

// Made with Bob
