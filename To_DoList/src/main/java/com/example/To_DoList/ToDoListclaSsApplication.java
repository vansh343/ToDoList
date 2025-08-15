package com.example.To_DoList;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
@Controller
public class ToDoListclaSsApplication {

	public static void main(String[] args) {
		SpringApplication.run(ToDoListclaSsApplication.class, args);
	}
    @GetMapping("/")
    public String home() {
        return "redirect:/todolist.html";
    }
}
