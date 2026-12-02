package com.example.demo;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

// shortcut: todos live in memory and are lost on restart, use a database if they must survive
@Service
class TodoService {

	private final Map<Long, Todo> todos = new ConcurrentSkipListMap<>();

	private final AtomicLong lastId = new AtomicLong();

	List<Todo> findAll() {
		return List.copyOf(todos.values());
	}

	Optional<Todo> findById(long id) {
		return Optional.ofNullable(todos.get(id));
	}

	Todo add(String title, String description) {
		Todo todo = new Todo(lastId.incrementAndGet(), title, description, false);
		todos.put(todo.id(), todo);
		return todo;
	}

	void complete(long id) {
		todos.computeIfPresent(id, (key, todo) -> new Todo(id, todo.title(), todo.description(), true));
	}

}
