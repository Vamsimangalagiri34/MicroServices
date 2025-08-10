package com.vamsi.ServiceResgistory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;


@SpringBootApplication
@EnableEurekaServer
public class ServiceResgistoryApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceResgistoryApplication.class, args);
	}

}
