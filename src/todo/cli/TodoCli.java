package todo.cli;

import todo.model.*;
import todo.service.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class TodoCli {
    private final AuthService auth;
    private final ListService lists;
    private final TaskService tasks;
    private final Scanner input;

    public TodoCli(AuthService auth, ListService lists, TaskService tasks, Scanner input) {
        this.auth = auth;
        this.lists = lists;
        this.tasks = tasks;
        this.input = input;
    }

    public void run() {
        while (true) {
            System.out.println(auth.isLoggedIn()
                    ? "\n3. خروج از حساب\n4. ایجاد فهرست\n5. مشاهده فهرست ها\n6. حذف فهرست\n7. افزودن کار\n8. مشاهده کارها\n9. ویرایش کار\n10. تغییر وضعیت\n11. حذف کار\n12. کارهای عقب افتاده\n0. پایان"
                    : "\n1. ثبت نام\n2. ورود\n0. پایان");
            if (!input.hasNextLine()) return;
            try {
                int choice = number("انتخاب");
                if (choice == 0) return;
                if (choice >= 3 && choice <= 12) auth.requireUserId();
                switch (choice) {
                    case 1 -> { if (auth.isLoggedIn()) throw new IllegalStateException("ابتدا خارج شوید"); auth.register(read("نام کاربری"), read("رمز عبور")); System.out.println("ثبت نام موفق"); }
                    case 2 -> { auth.login(read("نام کاربری"), read("رمز عبور")); System.out.println("ورود موفق"); }
                    case 3 -> { auth.logout(); System.out.println("خروج موفق"); }
                    case 4 -> { TodoList l = lists.create(read("نام فهرست")); System.out.println("فهرست ایجاد شد: " + l.id()); }
                    case 5 -> { var result = lists.view(); if (result.isEmpty()) System.out.println("فهرستی وجود ندارد"); for (ListSummary l : result) System.out.println(l.id() + " | " + l.name() + " | باقی مانده: " + l.remaining()); }
                    case 6 -> { lists.delete(number("شناسه فهرست")); System.out.println("فهرست حذف شد"); }
                    case 7 -> add();
                    case 8 -> { var result = tasks.view(number("شناسه فهرست")); if (result.isEmpty()) System.out.println("کاری وجود ندارد"); for (Task t : result) show(t); }
                    case 9 -> edit();
                    case 10 -> { int id = number("شناسه کار"); int status = number("وضعیت (1 انجام شده، 0 انجام نشده)"); if (status != 0 && status != 1) throw new IllegalArgumentException("وضعیت نامعتبر است"); tasks.changeStatus(id, status == 1); System.out.println("وضعیت تغییر کرد"); }
                    case 11 -> { int id = number("شناسه کار"); boolean confirmed = read("حذف شود؟ (y/n)").strip().equalsIgnoreCase("y"); tasks.delete(id, confirmed); System.out.println(confirmed ? "کار حذف شد" : "حذف لغو شد"); }
                    case 12 -> { var result = tasks.overdue(); if (result.isEmpty()) System.out.println("کار عقب افتاده ای وجود ندارد"); for (OverdueTask item : result) { System.out.print(item.listName() + " | "); show(item.task()); } }
                    default -> System.out.println("انتخاب نامعتبر");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            } catch (DateTimeParseException e) {
                System.out.println("تاریخ نامعتبر است");
            } catch (java.util.NoSuchElementException e) {
                return;
            }
        }
    }

    private void add() {
        int id = number("شناسه فهرست");
        Task t = tasks.add(id, read("عنوان"), priority(), date());
        System.out.println("کار ایجاد شد: " + t.id());
    }

    private void edit() {
        int id = number("شناسه کار");
        tasks.edit(id, read("عنوان جدید"), priority(), date());
        System.out.println("کار ویرایش شد");
    }

    private Priority priority() {
        return switch (number("اولویت (1 کم، 2 متوسط، 3 زیاد)")) {
            case 1 -> Priority.LOW;
            case 2 -> Priority.MEDIUM;
            case 3 -> Priority.HIGH;
            default -> throw new IllegalArgumentException("اولویت نامعتبر است");
        };
    }

    private LocalDate date() {
        String value = read("مهلت میلادی (YYYY-MM-DD، خالی = بدون مهلت)").strip();
        if (value.isEmpty()) return null;
        if (!value.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) throw new IllegalArgumentException("تاریخ نامعتبر است");
        return LocalDate.parse(value);
    }

    private void show(Task t) {
        String priority = switch (t.details().priority()) {
            case LOW -> "کم";
            case MEDIUM -> "متوسط";
            case HIGH -> "زیاد";
        };
        System.out.println(t.id() + " | " + t.details().title() + " | " + priority + " | "
                + (t.details().dueDate() == null ? "بدون مهلت" : t.details().dueDate()) + " | "
                + (t.done() ? "انجام شده" : "انجام نشده"));
    }

    private int number(String label) {
        try {
            return Integer.parseInt(read(label).strip());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("عدد نامعتبر است");
        }
    }

    private String read(String label) {
        System.out.print(label + ": ");
        return input.nextLine();
    }
}
