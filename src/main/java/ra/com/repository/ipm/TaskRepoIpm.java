package ra.com.repository.ipm;

import org.springframework.stereotype.Repository;
import ra.com.dto.TaskDtoUpdate;
import ra.com.model.Task;
import ra.com.repository.ITask;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;
@Repository
public class TaskRepoIpm implements ITask{

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Task> findAll() {
        List<Task> list = entityManager.createQuery("from Task ", Task.class).getResultList();
        return list;
    }

    @Override
    public boolean save(Task task) {
        try {
            entityManager.persist(task);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean isExistTaskName(String task_name) {
        List<Task> list = entityManager.createQuery("from Task t where t.task_name like :task_name", Task.class)
                .setParameter("task_name" , task_name).getResultList();
        return !list.isEmpty();
    }

    @Override
    public boolean isExistTaskNameUpdate(String task_name, int id) {
        List<Task> list = entityManager.createQuery("from Task  t where t.task_name like :task_name and t.id <> :id",Task.class)
                .setParameter("task_name" , task_name)
                .setParameter("id" , id).getResultList();
        return !list.isEmpty();
    }

    @Override
    public boolean updateTask(Task task) {
        try {
            entityManager.merge(task);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteTask(int id) {
        Task task = findById(id);
        try {
            entityManager.remove(task);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Task findById(int id) {
        Task task = entityManager.createQuery("from Task t where t.id =:id", Task.class)
                .setParameter("id" , id).getSingleResult();
        return task;
    }
}
