package todo.repository;

import todo.model.*;
import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    Optional<Task> findById(int id);
    List<Task> findByList(int listId);
    Task add(int listId, TaskDetails details);
    void update(Task task);
    void delete(int id);
}
