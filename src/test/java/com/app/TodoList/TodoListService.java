package com.app.TodoList;

import java.util.HashMap;

import org.springframework.stereotype.Component;

import com.app.TodoList.data.Todo;

@Component
public class TodoListService {
    HashMap<Integer, Todo> allTodo = new HashMap<>();

    public HashMap<Integer, Todo> getAllTodo(){
        return allTodo;
    }
    public Todo updateTodo(Todo todo){
        int id = todo.getId();
        allTodo.get(id).setTaskName(todo.getTaskName());
        allTodo.get(id).setStatus(todo.getStatus());
        return allTodo.get(id);
    }
    public HashMap<Integer, Todo> deleteTodo(int id) {
        allTodo.remove(id);
        return allTodo;
    }
    public Todo addTodo(Todo todo) {
        System.out.println(todo.getTaskName());
        allTodo.put(todo.getId(), todo);
        return todo; 
    }
}
