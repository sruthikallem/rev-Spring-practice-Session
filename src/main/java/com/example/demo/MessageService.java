package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class MessageService {
	public void MessaggeService() {
		System.out.println("MessageService constructor callled: Bean created");
	}
	public String getMessage() {
		return "Hello fromm MessageService class: Singleton Bean";
		}

}
