package com.example.demo;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication

//this annotation is convenient shortcut,combine of 3 annotation @Configuration, @EnableAutoConfiguration, @ComponentScan. It is typically used on the main class of a springBoot application
//to enable auto-configuration, componenet scanning, and to define the application contex.
public class DemoApplication {


	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}


}
