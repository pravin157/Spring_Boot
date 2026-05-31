package com.example.s_project;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.PrivateKey;

@RestController
@RequestMapping("/api/v1/todo")
public class TodoController {
    @Autowired
    private TodoService todoService;

    @GetMapping("/get")
    String getTodo(){
        todoService.printTodo();
        return "todo";
    }

    //Path variable used
      // {} getting  the id and then pass them in  an argument
    @GetMapping("/{id}")
    String getTodoId(@PathVariable long id){
        return "todo id" + id;
    }

    //Request Para
    @GetMapping
    String getTodoIdPara(@RequestParam("toDoId") long id){
        return "todo id" + id;
    }

    @PostMapping("/create")
    String CreateUser(@RequestBody String Body){
        return Body;
    }

    //update

    @PutMapping("/{id}")
    String UpdateTodoIdPara(@PathVariable  long id){
        return "updated todo id" + id;
    }

    @DeleteMapping("/{id}")
    String DeleteTodoIdPara(@PathVariable long id){
        return "Deleted todo id" + id;
    }

}
