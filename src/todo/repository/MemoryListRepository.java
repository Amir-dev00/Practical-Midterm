package todo.repository;

import todo.model.TodoList;
import java.util.*;

public class MemoryListRepository implements ListRepository {
    private final Map<Integer, TodoList> lists = new LinkedHashMap<>();
    private int nextId = 1;

    public Optional<TodoList> findById(int id) {
        return Optional.ofNullable(lists.get(id));
    }

    public List<TodoList> findByUser(int userId) {
        return lists.values().stream().filter(l -> l.userId() == userId).toList();
    }

    public TodoList add(int userId, String name) {
        TodoList list = new TodoList(nextId++, userId, name);
        lists.put(list.id(), list);
        return list;
    }

    public void delete(int id) {
        lists.remove(id);
    }
}
