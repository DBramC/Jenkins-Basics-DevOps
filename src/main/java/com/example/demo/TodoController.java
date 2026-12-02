package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/todos")
class TodoController {

	private final TodoService service;

	TodoController(TodoService service) {
		this.service = service;
	}

	@GetMapping
	String list(Model model) {
		model.addAttribute("todos", service.findAll());
		return "list";
	}

}
