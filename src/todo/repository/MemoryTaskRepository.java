package todo.repository;

import todo.model.*;
import java.util.*;

public class MemoryTaskRepository implements TaskRepository {
    private final Map<Integer, Task> tasks = new LinkedHashMap<>();
    private int nextId = 1;

    public Optional<Task> findById(int id) {
        return Optional.ofNullable(tasks.get(id));
    }

    public List<Task> findByList(int listId) {
        return tasks.values().stream().filter(t -> t.listId() == listId).toList();
    }

    public Task add(int listId, TaskDetails details) {
        Task task = new Task(nextId++, listId, details, false);
        tasks.put(task.id(), task);
        return task;
    }

    public void update(Task task) {
        if (!tasks.containsKey(task.id())) throw new IllegalStateException("مورد یافت نشد");
        tasks.put(task.id(), task);
    }

    public void delete(int id) {
        tasks.remove(id);
    }
}
