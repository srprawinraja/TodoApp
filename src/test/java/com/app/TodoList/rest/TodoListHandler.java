package com.app.TodoList.rest;

import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.app.TodoList.TodoListService;
import com.app.TodoList.data.Todo;

@RestController
public class TodoListHandler {
   
    private TodoListService todoListService;
    @Autowired
    public TodoListHandler(TodoListService todoListService){
        this.todoListService = todoListService;
    }
    
    @GetMapping
    public HashMap<Integer, Todo> getAllTodo(){
        return todoListService.getAllTodo();
    }
    @PatchMapping
    public Todo update(@RequestBody Todo todo){
        return todoListService.updateTodo(todo);
    }
    @DeleteMapping("/{id}")
    public HashMap<Integer, Todo> deleteTodo(@PathVariable int id) {
        return todoListService.deleteTodo(id);
    }
    @PostMapping
    public Todo addTodo(@RequestBody Todo todo) {
        return todoListService.addTodo(todo);
    }
}
