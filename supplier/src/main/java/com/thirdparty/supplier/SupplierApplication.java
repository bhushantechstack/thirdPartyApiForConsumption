package com.thirdparty.supplier;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SupplierApplication {

	public static void main(String[] args) {
		System.out.println("Supplier service is running");
		SpringApplication.run(SupplierApplication.class, args);
	}

}
