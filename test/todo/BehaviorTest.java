package todo;

import todo.model.*;
import todo.repository.*;
import todo.service.*;
import java.time.*;
import java.util.*;

public class BehaviorTest {
    private static class TestClock extends Clock {
        private LocalDate date = LocalDate.of(2030, 1, 1);
        public ZoneId getZone() { return ZoneOffset.UTC; }
        public Clock withZone(ZoneId zone) { return this; }
        public Instant instant() { return date.atStartOfDay(ZoneOffset.UTC).toInstant(); }
    }

    private static void check(boolean value) {
        if (!value) throw new AssertionError("Unexpected result");
    }

    private static void reject(Runnable action, String message) {
        try {
            action.run();
            throw new AssertionError("Expected rejection: " + message);
        } catch (IllegalArgumentException | IllegalStateException e) {
            check(e.getMessage().equals(message));
        }
    }

    private static void pass(int story) {
        System.out.println("Story " + story + ": PASS");
    }

    public static void main(String[] args) {
        var users = new MemoryUserRepository();
        var lists = new MemoryListRepository();
        var tasks = new MemoryTaskRepository();
        var clock = new TestClock();
        var auth = new AuthService(users, new PasswordHasher());
        var ls = new ListService(auth, lists, tasks);
        var ts = new TaskService(auth, ls, tasks, clock);
        var today = clock.date;

        reject(() -> auth.register(" ", "password"), "نام کاربری و رمز عبور الزامی است");
        reject(() -> auth.register("alice", "1234567"), "رمز عبور باید حداقل ۸ نویسه باشد");
        auth.register(" alice ", "password1");
        reject(() -> auth.register("alice", "password2"), "نام کاربری تکراری است");
        auth.register("bob", "password2");
        check(!users.findByUsername("alice").orElseThrow().passwordHash().equals("password1"));
        pass(1);

        reject(() -> auth.login("alice", "wrong"), "نام کاربری یا رمز عبور اشتباه است");
        check(!auth.isLoggedIn());
        auth.login("alice", "password1");
        check(auth.isLoggedIn());
        pass(2);

        auth.logout();
        reject(() -> ls.create("x"), "ابتدا وارد حساب شوید");
        reject(ls::view, "ابتدا وارد حساب شوید");
        reject(() -> ls.delete(1), "ابتدا وارد حساب شوید");
        reject(() -> ts.add(1, "x", Priority.LOW, null), "ابتدا وارد حساب شوید");
        reject(() -> ts.view(1), "ابتدا وارد حساب شوید");
        reject(() -> ts.edit(1, "x", Priority.LOW, null), "ابتدا وارد حساب شوید");
        reject(() -> ts.changeStatus(1, true), "ابتدا وارد حساب شوید");
        reject(() -> ts.delete(1, true), "ابتدا وارد حساب شوید");
        reject(ts::overdue, "ابتدا وارد حساب شوید");
        auth.login("alice", "password1");
        pass(3);

        check(ls.view().isEmpty());
        reject(() -> ls.create(" "), "نام فهرست باید بین ۱ تا ۴۰ نویسه باشد");
        reject(() -> ls.create("x".repeat(41)), "نام فهرست باید بین ۱ تا ۴۰ نویسه باشد");
        var a = ls.create(" Study ");
        var b = ls.create("Home");
        var empty = ls.create("x".repeat(40));
        reject(() -> ls.create("Study"), "نام فهرست تکراری است");
        check(a.name().equals("Study") && a.id() != b.id());
        pass(4);

        check(ls.view().size() == 3 && ls.view().stream().allMatch(l -> l.remaining() == 0));
        pass(5);

        ls.delete(empty.id());
        check(ls.view().size() == 2);
        reject(() -> ls.delete(999), "مورد یافت نشد");
        var x = ts.add(a.id(), "Task", Priority.HIGH, today);
        reject(() -> ls.delete(a.id()), "فهرست خالی نیست");
        ts.changeStatus(x.id(), true);
        reject(() -> ls.delete(a.id()), "فهرست خالی نیست");
        ts.changeStatus(x.id(), false);
        pass(6);

        reject(() -> ts.add(a.id(), " ", Priority.LOW, null), "عنوان باید بین ۱ تا ۸۰ نویسه باشد");
        reject(() -> ts.add(a.id(), "x".repeat(81), Priority.LOW, null), "عنوان باید بین ۱ تا ۸۰ نویسه باشد");
        reject(() -> ts.add(a.id(), "x", null, null), "اولویت نامعتبر است");
        reject(() -> ts.add(a.id(), "x", Priority.LOW, today.minusDays(1)), "مهلت نمی تواند قبل از امروز باشد");
        var y = ts.add(a.id(), " Task ", Priority.MEDIUM, today);
        var z = ts.add(b.id(), "No deadline", Priority.LOW, null);
        var longTask = ts.add(b.id(), "x".repeat(80), Priority.LOW, today.plusDays(2));
        check(y.id() != x.id() && !y.done() && y.details().title().equals("Task"));
        pass(7);

        check(ts.view(a.id()).equals(List.of(x, y)) && z.details().dueDate() == null);
        reject(() -> ts.view(999), "مورد یافت نشد");
        pass(8);

        reject(() -> ts.edit(y.id(), "Changed", Priority.LOW, today.minusDays(1)), "مهلت نمی تواند قبل از امروز باشد");
        check(ts.view(a.id()).get(1).equals(y));
        ts.edit(y.id(), "Changed", Priority.HIGH, null);
        check(ts.view(a.id()).get(1).details().equals(new TaskDetails("Changed", Priority.HIGH, null)));
        ts.changeStatus(y.id(), true);
        reject(() -> ts.edit(y.id(), "x", Priority.LOW, null), "کار انجام شده قابل ویرایش نیست");
        pass(9);

        reject(() -> ts.changeStatus(y.id(), true), "وضعیت تغییر نکرده است");
        check(ls.view().get(0).remaining() == 1);
        ts.changeStatus(y.id(), false);
        check(ls.view().get(0).remaining() == 2);
        pass(10);

        ts.delete(y.id(), false);
        check(ts.view(a.id()).size() == 2);
        ts.changeStatus(y.id(), true);
        ts.delete(y.id(), true);
        var disposable = ts.add(a.id(), "Delete", Priority.LOW, null);
        ts.delete(disposable.id(), true);
        check(ts.view(a.id()).size() == 1);
        pass(11);

        var equalDate = ts.add(b.id(), "Same date", Priority.HIGH, today);
        var completed = ts.add(b.id(), "Completed", Priority.LOW, today);
        ts.changeStatus(completed.id(), true);
        check(ts.overdue().isEmpty());
        clock.date = today.plusDays(3);
        check(ts.overdue().stream().map(t -> t.task().id()).toList().equals(List.of(x.id(), equalDate.id(), longTask.id())));
        check(ts.overdue().get(1).listName().equals("Home"));
        auth.logout();
        auth.login("bob", "password2");
        check(ls.view().isEmpty() && ts.overdue().isEmpty());
        ls.create("Study");
        reject(() -> ls.delete(a.id()), "مورد یافت نشد");
        reject(() -> ts.view(a.id()), "مورد یافت نشد");
        reject(() -> ts.add(a.id(), "x", Priority.LOW, null), "مورد یافت نشد");
        reject(() -> ts.edit(x.id(), "x", Priority.LOW, null), "مورد یافت نشد");
        reject(() -> ts.changeStatus(x.id(), true), "مورد یافت نشد");
        reject(() -> ts.delete(x.id(), true), "مورد یافت نشد");
        auth.logout();
        auth.login("alice", "password1");
        check(ts.view(a.id()).equals(List.of(x)));
        pass(12);
        System.out.println("Ownership, login protection and rejected-operation checks: PASS");
    }
}
