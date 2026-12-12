package com.example.demo.dto;

import com.example.demo.entity.Status;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateToDo {

    private String name;

    private String description;

    private Status status;

}
