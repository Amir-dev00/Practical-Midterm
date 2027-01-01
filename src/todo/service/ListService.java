package todo.service;

import todo.model.*;
import todo.repository.*;
import java.util.List;

public class ListService {
    private final AuthService auth;
    private final MemoryListRepository lists;
    private final MemoryTaskRepository tasks;

    public ListService(AuthService auth, MemoryListRepository lists, MemoryTaskRepository tasks) {
        this.auth = auth;
        this.lists = lists;
        this.tasks = tasks;
    }

    public TodoList create(String name) {
        int userId = auth.requireUserId();
        name = name == null ? "" : name.strip();
        if (name.isEmpty() || name.codePointCount(0, name.length()) > 40)
            throw new IllegalArgumentException("نام فهرست باید بین ۱ تا ۴۰ نویسه باشد");
        for (TodoList list : lists.findByUser(userId))
            if (list.name().equals(name)) throw new IllegalArgumentException("نام فهرست تکراری است");
        return lists.add(userId, name);
    }

    public List<ListSummary> view() {
        int userId = auth.requireUserId();
        return lists.findByUser(userId).stream()
                .map(l -> new ListSummary(l.id(), l.name(),
                        tasks.findByList(l.id()).stream().filter(t -> !t.done()).count()))
                .toList();
    }

    public TodoList requireOwned(int id) {
        int userId = auth.requireUserId();
        return lists.findById(id).filter(l -> l.userId() == userId)
                .orElseThrow(() -> new IllegalArgumentException("مورد یافت نشد"));
    }

    public void delete(int id) {
        requireOwned(id);
        if (!tasks.findByList(id).isEmpty())
            throw new IllegalStateException("فهرست خالی نیست");
        lists.delete(id);
    }
}
