package ra.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.Errors;
import ra.com.dto.TaskDtoCreate;
import ra.com.dto.TaskDtoUpdate;
import ra.com.model.Task;
import ra.com.repository.ipm.TaskRepoIpm;

import javax.transaction.Transactional;
import java.util.List;

@Service
public class TaskService {
    @Autowired
    private TaskRepoIpm taskRepoIpm;

    @Autowired
    private UploadService uploadService;

    public List<Task> findAll(){
        return taskRepoIpm.findAll();
    }
    @Transactional
    public boolean save(TaskDtoCreate taskDtoCreate , Errors errors){
        String url = uploadService.upload(taskDtoCreate.getAttachment_url());

        boolean isExists = taskRepoIpm.isExistTaskName(taskDtoCreate.getTask_name());
        if(isExists){
            errors.rejectValue("task_name" , "duplicate" , "task da ton tai");
            return false;
        }

        Task task = new Task(
                taskDtoCreate.getId(),
                taskDtoCreate.getTask_name(),
                taskDtoCreate.getAssigned_name(),
                taskDtoCreate.getDue_date(),
                taskDtoCreate.getPriority(),
                url,
                taskDtoCreate.getDescription(),
                taskDtoCreate.getStatus()
        );
        return taskRepoIpm.save(task);
    }

    public TaskDtoUpdate findbyId(int id){
        Task task = taskRepoIpm.findById(id);

        TaskDtoUpdate taskDtoUpdate = new TaskDtoUpdate(
                task.getId(),
                task.getTask_name(),
                task.getAssigned_name(),
                task.getDue_date(),
                task.getPriority(),
                task.getAttachment_url(),
                null,
                task.getDescription(),
                task.getStatus()
        );
        return taskDtoUpdate;
    }
    @Transactional
    public boolean updateTask(TaskDtoUpdate taskDtoUpdate , Errors errors){
        boolean isExist = taskRepoIpm.isExistTaskNameUpdate(taskDtoUpdate.getTask_name(), taskDtoUpdate.getId());
        if(isExist){
            errors.rejectValue("task_name" , "duplicate" , "task name da ton tai");
            return false;
        }

        String urlUpdate ;
        if(taskDtoUpdate.getAttachment_url() != null &&  !taskDtoUpdate.getAttachment_url().getOriginalFilename().isEmpty()){
            urlUpdate = uploadService.upload(taskDtoUpdate.getAttachment_url());
        }else {
            urlUpdate = taskDtoUpdate.getOldUrl();
        }
        Task task = new Task(
                taskDtoUpdate.getId(),
                taskDtoUpdate.getTask_name(),
                taskDtoUpdate.getAssigned_name(),
                taskDtoUpdate.getDue_date(),
                taskDtoUpdate.getPriority(),
                urlUpdate,
                taskDtoUpdate.getDescription(),
                taskDtoUpdate.getStatus()
        );
        return taskRepoIpm.updateTask(task);
    }
    @Transactional
    public boolean deleteTask(int id){
        return taskRepoIpm.deleteTask(id);
    }
}
