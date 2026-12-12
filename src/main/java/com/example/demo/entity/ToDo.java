package com.example.demo.entity;

import lombok.*;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ToDo {

    @Id
    private UUID todoId;

    private String name;

    private String description;

    private Status status;

    private LocalDateTime createTime;

}
