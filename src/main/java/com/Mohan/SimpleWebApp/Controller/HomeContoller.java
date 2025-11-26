package com.Mohan.SimpleWebApp.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
public class HomeContoller {
	@RequestMapping("/")
	public String greet() {
		return "Mohan Page !!";
	}
	@RequestMapping("mohan")
	public String mohan() {
		return "Eyy ra Mohan";
	}
}
	