package ra.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ra.com.dto.TaskDtoCreate;
import ra.com.dto.TaskDtoUpdate;
import ra.com.model.Task;
import ra.com.service.TaskService;

import javax.validation.Valid;
import java.rmi.MarshalledObject;
import java.util.List;

@Controller
@RequestMapping("/task")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/findall")
    public String findAll(Model model){
        List<Task> listTask = taskService.findAll();
        model.addAttribute("listTask" , listTask);
        return "task";
    }

    @GetMapping("/add")
    public String showFormAdd(Model model){
        TaskDtoCreate taskDtoCreate = new TaskDtoCreate();
        model.addAttribute("taskDtoCreate" , taskDtoCreate);
        return "addTask";
    }

    @PostMapping("/add")
    public String addTask(@Valid @ModelAttribute("taskDtoCreate") TaskDtoCreate taskDtoCreate, BindingResult bindingResult,Model model){
        if(bindingResult.hasErrors()){
            return "addTask";
        }
        boolean result = taskService.save(taskDtoCreate,bindingResult);
        if(bindingResult.hasErrors()){
            return "addTask";
        }

        if (result) {
            return "redirect:/task/findall";
        }
        else {
            return "error";
        }
    }

    @GetMapping("/update")
    public String showFormUpdate(@RequestParam("id") int id, Model model){
        TaskDtoUpdate taskDtoUpdate =taskService.findbyId(id);
        model.addAttribute("taskDtoUpdate" , taskDtoUpdate);
        return "updateTask";
    }

    @PostMapping("/update")
    public String updateTask(@Valid @ModelAttribute("taskDtoUpdate") TaskDtoUpdate taskDtoUpdate,BindingResult bindingResult,Model model){
        if(bindingResult.hasErrors()){
            return "updateTask";
        }
        boolean result = taskService.updateTask(taskDtoUpdate,bindingResult);
        if(bindingResult.hasErrors()){
            return "updateTask";
        }

        if (result){
            return "redirect:/task/findall";
        }
        else {
            return "error";
        }
    }

    @GetMapping("/delete")
    public String deleteTask(@RequestParam("id") int id){
        boolean result = taskService.deleteTask(id);
        if(result){
            return "redirect:/task/findall";
        }
        else {
            return "error";
        }
    }

}
