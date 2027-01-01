package todo.model;

public record Task(int id, int listId, TaskDetails details, boolean done) {
    public Task withDetails(TaskDetails value) {
        return new Task(id, listId, value, done);
    }

    public Task withDone(boolean value) {
        return new Task(id, listId, details, value);
    }
}
