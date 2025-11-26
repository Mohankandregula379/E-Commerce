package com.Mohan.SimpleWebApp.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
public class LoginController {
	@RequestMapping("/Login")
	public String Login() {
		return "Login Page ki vacham ";
	}
}
