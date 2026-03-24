package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CseController {
	@GetMapping("/cse/home")
	public String rocks() {
		return "Welcome to Cse Kubernets";
	}
}
