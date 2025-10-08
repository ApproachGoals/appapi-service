package com.swc.appapi_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class AppapiServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AppapiServiceApplication.class, args);
	}

}
