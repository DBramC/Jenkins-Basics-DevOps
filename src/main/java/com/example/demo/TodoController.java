package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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

	@GetMapping("/new")
	String form() {
		return "new";
	}

	@PostMapping
	String create(@RequestParam String title, @RequestParam(defaultValue = "") String description, Model model) {
		if (title.isBlank()) {
			model.addAttribute("error", "Title is required.");
			model.addAttribute("description", description);
			return "new";
		}
		service.add(title.strip(), description.strip());
		return "redirect:/todos";
	}

}
