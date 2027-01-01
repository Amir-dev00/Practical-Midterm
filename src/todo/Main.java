package todo;

import todo.cli.TodoCli;
import todo.repository.*;
import todo.service.*;
import java.time.Clock;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var users = new MemoryUserRepository();
        var lists = new MemoryListRepository();
        var tasks = new MemoryTaskRepository();
        var auth = new AuthService(users, new PasswordHasher());
        var listService = new ListService(auth, lists, tasks);
        var taskService = new TaskService(auth, listService, tasks, Clock.systemDefaultZone());
        new TodoCli(auth, listService, taskService, new Scanner(System.in)).run();
    }
}
