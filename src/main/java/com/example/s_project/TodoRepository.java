package com.example.s_project;

import org.springframework.stereotype.Component;

@Component
public class TodoRepository {
    String getAllTodos(){
        return "Todos";
    }
}