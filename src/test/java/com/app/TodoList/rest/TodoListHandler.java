package com.app.TodoList.rest;

import java.util.HashMap;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.app.TodoList.data.Todo;

@RestController
public class TodoListHandler {
   
    HashMap<Integer, Todo> allTodo = new HashMap<>();
    
    @GetMapping
    public HashMap<Integer, Todo> getAllTodo(){
        return allTodo;
    }
    @PatchMapping
    public Todo update(@RequestBody Todo todo){
        int id = todo.getId();
        allTodo.get(id).setTaskName(todo.getTaskName());
        allTodo.get(id).setStatus(todo.getStatus());
        return allTodo.get(id);
    }
    @DeleteMapping("/{id}")
    public HashMap<Integer, Todo> deleteTodo(@PathVariable int id) {
        allTodo.remove(id);
        return allTodo;
    }
    @PostMapping
    public Todo addTodo(@RequestBody Todo todo) {
        System.out.println(todo.getTaskName());
        allTodo.put(todo.getId(), todo);
        return todo; 
    }
}
