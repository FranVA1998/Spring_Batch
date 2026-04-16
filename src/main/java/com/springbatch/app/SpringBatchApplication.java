package com.springbatch.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.springbatch.app")
public class SpringBatchApplication {
                                                                                                                                                                   
	public static void main(String[] args) {
		SpringApplication.run(SpringBatchApplication.class, args);
	}

}
