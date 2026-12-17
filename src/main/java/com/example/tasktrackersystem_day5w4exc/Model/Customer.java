package com.example.tasktrackersystem_day5w4exc.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Customer {
    private String ID;
    private String username;
    private double balance;
}
