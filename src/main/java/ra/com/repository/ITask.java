package ra.com.repository;

import ra.com.dto.TaskDtoUpdate;
import ra.com.model.Task;

import java.util.List;

public interface ITask {
    List<Task> findAll();

    boolean save(Task task);

    boolean isExistTaskName(String task_name);

    boolean isExistTaskNameUpdate(String task_name , int id);

    boolean updateTask(Task task);

    boolean deleteTask(int id);

    Task findById(int id);
}
