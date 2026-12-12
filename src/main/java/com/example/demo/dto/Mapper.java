package com.example.demo.dto;

import com.example.demo.entity.CreateToDo;
import com.example.demo.entity.Status;
import com.example.demo.entity.ToDo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Mapper {
    public static ToDo toToDo(CreateToDo toDo) {
        return new ToDo().builder()
                .todoId(UUID.randomUUID())
                .name(toDo.getName())
                .description(toDo.getDescription())
                .status(Status.NEW)
                .createTime(LocalDateTime.now())
                .build();
    }

    public static ToDo toToDo(UpdateToDo toDo) {
        return new ToDo().builder()
                .name(toDo.getName())
                .description(toDo.getDescription())
                .status(toDo.getStatus())
                .build();
    }
}
