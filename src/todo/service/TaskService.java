package todo.service;

import todo.model.*;
import todo.repository.*;
import java.time.*;
import java.util.*;

public class TaskService {
    private final AuthService auth;
    private final ListService listService;
    private final MemoryTaskRepository tasks;
    private final Clock clock;

    public TaskService(AuthService auth, ListService listService, MemoryTaskRepository tasks, Clock clock) {
        this.auth = auth;
        this.listService = listService;
        this.tasks = tasks;
        this.clock = clock;
    }

    public Task add(int listId, String title, Priority priority, LocalDate dueDate) {
        listService.requireOwned(listId);
        return tasks.add(listId, validate(title, priority, dueDate));
    }

    public List<Task> view(int listId) {
        listService.requireOwned(listId);
        return tasks.findByList(listId);
    }

    private Task requireOwned(int id) {
        auth.requireUserId();
        Task task = tasks.findById(id).orElseThrow(() -> new IllegalArgumentException("مورد یافت نشد"));
        listService.requireOwned(task.listId());
        return task;
    }

    public void edit(int id, String title, Priority priority, LocalDate dueDate) {
        Task task = requireOwned(id);
        if (task.done()) throw new IllegalStateException("کار انجام شده قابل ویرایش نیست");
        TaskDetails details = validate(title, priority, dueDate);
        tasks.update(task.withDetails(details));
    }

    public void changeStatus(int id, boolean done) {
        Task task = requireOwned(id);
        if (task.done() == done) throw new IllegalArgumentException("وضعیت تغییر نکرده است");
        tasks.update(task.withDone(done));
    }

    public void delete(int id, boolean confirmed) {
        requireOwned(id);
        if (confirmed) tasks.delete(id);
    }

    public List<OverdueTask> overdue() {
        auth.requireUserId();
        LocalDate today = LocalDate.now(clock);
        List<OverdueTask> result = new ArrayList<>();
        for (ListSummary list : listService.view()) {
            for (Task task : tasks.findByList(list.id())) {
                LocalDate date = task.details().dueDate();
                if (!task.done() && date != null && date.isBefore(today))
                    result.add(new OverdueTask(task, list.name()));
            }
        }
        result.sort(Comparator.comparing((OverdueTask item) -> item.task().details().dueDate())
                .thenComparingInt(item -> item.task().id()));
        return result;
    }

    private TaskDetails validate(String title, Priority priority, LocalDate dueDate) {
        title = title == null ? "" : title.strip();
        if (title.isEmpty() || title.codePointCount(0, title.length()) > 80)
            throw new IllegalArgumentException("عنوان باید بین ۱ تا ۸۰ نویسه باشد");
        if (priority == null) throw new IllegalArgumentException("اولویت نامعتبر است");
        if (dueDate != null && dueDate.isBefore(LocalDate.now(clock)))
            throw new IllegalArgumentException("مهلت نمی تواند قبل از امروز باشد");
        return new TaskDetails(title, priority, dueDate);
    }
}
