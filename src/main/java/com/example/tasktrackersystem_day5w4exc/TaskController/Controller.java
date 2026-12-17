package com.example.tasktrackersystem_day5w4exc.TaskController;

import com.example.tasktrackersystem_day5w4exc.Api.ApiResponse;
import com.example.tasktrackersystem_day5w4exc.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task-tracker")
public class Controller {

    ArrayList<Task> tasks = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Task> getTasks(){
        return tasks;
    }

    @PostMapping("/add")
    public ApiResponse addTask(@RequestBody Task task){
        tasks.add(task);
        return new ApiResponse("New Task has been Added Successfully");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateTask(@PathVariable int index, @RequestBody Task task){
        tasks.set(index, task);
        return new ApiResponse("The Task has been Updated Successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteTask(@PathVariable int index){
        tasks.remove(index);
        return new ApiResponse("The Task has been Deleted Successfully");
    }

    @PutMapping("/update/status/{ID}")
    public ApiResponse updateTaskStatus(@PathVariable String ID){
        for (Task task: tasks){
            if (task.getID().equalsIgnoreCase(ID)){
                task.setStatus(!task.isStatus());
                return new ApiResponse("Task Status has been Changed Successfully");
            }
        }
        return new ApiResponse("Task not Found");
    }

    @GetMapping("/search/{title}")
    public Task searchTaskByTitle(@PathVariable String title){
        for (Task task: tasks){
            if (task.getTitle().equalsIgnoreCase(title)){
                return task;
            }
        }
        return null;
    }
}
