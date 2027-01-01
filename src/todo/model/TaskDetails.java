package todo.model;

import java.time.LocalDate;

public record TaskDetails(String title, Priority priority, LocalDate dueDate) {}
