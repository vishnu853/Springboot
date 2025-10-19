package com.dada;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
@RequestMapping("/notification")
public class NotificationServiceApplication
{
	@GetMapping("/send")
	public String sendEmail()
	{
		return "Notification-Service Called";
	}
	
	public static void main(String[] args)
	{
		SpringApplication.run(NotificationServiceApplication.class, args);
	}

}
