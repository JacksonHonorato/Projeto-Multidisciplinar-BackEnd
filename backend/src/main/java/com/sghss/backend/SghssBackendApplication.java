
package com.sghss.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SghssBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(SghssBackendApplication.class, args);
        System.out.println("Servidor rodando na porta 8080 🚀");
    }
}
