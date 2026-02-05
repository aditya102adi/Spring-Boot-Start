package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/request")
public class Request {
	
	
	@GetMapping("/message")
	@ResponseBody
	public String getMessage() {
		return "Spring Boot Started";
	}
	
}
 