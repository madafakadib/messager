package com.example.demo.repository;

import com.example.demo.dto.Mapper;
import com.example.demo.dto.UpdateToDo;
import com.example.demo.entity.CreateToDo;
import com.example.demo.entity.ToDo;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ToDoRepository {
    private Long id = 1L;
    private Map<Long, ToDo> todos = new HashMap<>();

    public Map<Long, ToDo> getTodos() {
        return todos;
    }

    public ToDo getTodo(Long id) {
        return todos.get(id);
    }

    public void addToDo(CreateToDo toDo) {
        ToDo newToDo = Mapper.toToDo(toDo);
        todos.put(id, newToDo);
        id++;
    }

    public void update (Long id, UpdateToDo todo) {
        ToDo newToDo = Mapper.toToDo(todo);
        todos.put(id, newToDo);
    }
}
