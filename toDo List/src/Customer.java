import java.util.ArrayList;

class Customer {

    private int id;
    private String name;
    private String email;
    private String password;

    private ArrayList<Task> tasks;

    public Customer(int id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.tasks = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public void removeTask(int taskId) {

        for (int i = 0; i < tasks.size(); i++) {

            if (tasks.get(i).getId() == taskId) {
                tasks.remove(i);
                System.out.println("Task removed successfully");
                return;
            }
        }

        System.out.println("Task not found");
    }

    public Task findTask(int taskId) {

        for (Task task : tasks) {

            if (task.getId() == taskId) {
                return task;
            }
        }

        return null;
    }

    public void viewTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available");
            return;
        }

        for (Task task : tasks) {
            System.out.println("--------------------");
            System.out.println(task);
        }
    }
}