package com.app.TodoList.data;

public class Todo {
    private int id;
    private String taskName;
    private boolean status;
    private static int noOfTask=0;

    public Todo() {
        this.id = noOfTask++;
    }

    public Todo(String taskName) {
        this.id = noOfTask++;
        this.taskName = taskName;
    }

    public int getId() {
        return id;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
    
}
