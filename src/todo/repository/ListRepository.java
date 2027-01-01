package todo.repository;

import todo.model.TodoList;
import java.util.List;
import java.util.Optional;

public interface ListRepository {
    Optional<TodoList> findById(int id);
    List<TodoList> findByUser(int userId);
    TodoList add(int userId, String name);
    void delete(int id);
}
