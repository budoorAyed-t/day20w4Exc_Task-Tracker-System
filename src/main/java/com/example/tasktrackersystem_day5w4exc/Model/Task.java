package com.example.tasktrackersystem_day5w4exc.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Task {
    private String ID;
    private String title;
    private String description;
    private boolean status;
}
