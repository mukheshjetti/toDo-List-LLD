import java.util.*;

public class App {

    static Scanner sc = new Scanner(System.in);

    // Only one admin
    static final String ADMIN_NAME = "admin";
    static final String ADMIN_PASSWORD = "admin@875";

    // All customers
    static ArrayList<Customer> customers = new ArrayList<>();

    static int customerId = 1;
    static int taskId = 1;

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       WELCOME TO TODO LIST     ");
        System.out.println("================================");

        while (true) {

            System.out.println("\n1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Exit");

            System.out.print("Select option: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    adminLogin();
                    break;

                case 2:
                    customerLogin();
                    break;

                case 3:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }

    // =========================
    // ADMIN LOGIN
    // =========================

    static void adminLogin() {

        System.out.print("Enter admin name: ");
        String name = sc.next();

        System.out.print("Enter password: ");
        String password = sc.next();

        if (name.equals(ADMIN_NAME)
                && password.equals(ADMIN_PASSWORD)) {

            System.out.println("Admin login successful");

            adminMenu();

        } else {

            System.out.println("Invalid admin credentials");
        }
    }

    // =========================
    // ADMIN MENU
    // =========================

    static void adminMenu() {

        while (true) {

            System.out.println("\n========== ADMIN MENU ==========");
            System.out.println("1. Add Customer");
            System.out.println("2. Remove Customer");
            System.out.println("3. Edit Customer");
            System.out.println("4. View Customers");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addCustomer();
                    break;

                case 2:
                    removeCustomer();
                    break;

                case 3:
                    editCustomer();
                    break;

                case 4:
                    viewCustomers();
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // =========================
    // ADD CUSTOMER
    // =========================

    static void addCustomer() {

        System.out.print("Enter customer name: ");
        String name = sc.next();

        System.out.print("Enter email: ");
        String email = sc.next();

        System.out.print("Enter password: ");
        String password = sc.next();

        Customer customer =
                new Customer(customerId++, name, email, password);

        customers.add(customer);

        System.out.println("Customer created successfully");
    }

    // =========================
    // REMOVE CUSTOMER
    // =========================

    static void removeCustomer() {

        System.out.print("Enter customer ID: ");
        int id = sc.nextInt();

        for (int i = 0; i < customers.size(); i++) {

            if (customers.get(i).getId() == id) {

                customers.remove(i);

                System.out.println("Customer removed successfully");

                return;
            }
        }

        System.out.println("Customer not found");
    }

    // =========================
    // EDIT CUSTOMER
    // =========================

    static void editCustomer() {

        System.out.print("Enter customer ID: ");
        int id = sc.nextInt();

        Customer customer = findCustomer(id);

        if (customer == null) {
            System.out.println("Customer not found");
            return;
        }

        System.out.print("Enter new name: ");
        String name = sc.next();

        System.out.print("Enter new email: ");
        String email = sc.next();

        customer.setName(name);
        customer.setEmail(email);

        System.out.println("Customer updated successfully");
    }

    // =========================
    // VIEW CUSTOMERS
    // =========================

    static void viewCustomers() {

        if (customers.isEmpty()) {

            System.out.println("No customers available");

            return;
        }

        for (Customer customer : customers) {

            System.out.println("----------------------------");
            System.out.println("ID: " + customer.getId());
            System.out.println("Name: " + customer.getName());
            System.out.println("Email: " + customer.getEmail());
            System.out.println("Tasks: " +
                    customer.getTasks().size());
        }
    }

    // =========================
    // CUSTOMER LOGIN
    // =========================

    static void customerLogin() {

        System.out.print("Enter email: ");
        String email = sc.next();

        System.out.print("Enter password: ");
        String password = sc.next();

        Customer customer = null;

        for (Customer c : customers) {

            if (c.getEmail().equals(email)
                    && c.getPassword().equals(password)) {

                customer = c;
                break;
            }
        }

        if (customer == null) {

            System.out.println("Invalid email or password");

            return;
        }

        System.out.println("Login successful");

        customerMenu(customer);
    }

    // =========================
    // CUSTOMER MENU
    // =========================

    static void customerMenu(Customer customer) {

        while (true) {

            System.out.println("\n======== TODO MENU ========");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. Edit Task");
            System.out.println("4. View Tasks");
            System.out.println("5. Mark Task Completed");
            System.out.println("6. Logout");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addTask(customer);
                    break;

                case 2:
                    removeTask(customer);
                    break;

                case 3:
                    editTask(customer);
                    break;

                case 4:
                    customer.viewTasks();
                    break;

                case 5:
                    completeTask(customer);
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // =========================
    // ADD TASK
    // =========================

    static void addTask(Customer customer) {

        sc.nextLine();

        System.out.print("Enter task title: ");
        String title = sc.nextLine();

        System.out.print("Enter description: ");
        String description = sc.nextLine();

        Task task =
                new Task(taskId++, title, description);

        customer.addTask(task);

        System.out.println("Task added successfully");
    }

    // =========================
    // REMOVE TASK
    // =========================

    static void removeTask(Customer customer) {

        System.out.print("Enter task ID: ");
        int id = sc.nextInt();

        customer.removeTask(id);
    }

    // =========================
    // EDIT TASK
    // =========================

    static void editTask(Customer customer) {

        System.out.print("Enter task ID: ");
        int id = sc.nextInt();

        Task task = customer.findTask(id);

        if (task == null) {

            System.out.println("Task not found");

            return;
        }

        sc.nextLine();

        System.out.print("Enter new title: ");
        String title = sc.nextLine();

        System.out.print("Enter new description: ");
        String description = sc.nextLine();

        task.setTitle(title);
        task.setDescription(description);

        System.out.println("Task updated successfully");
    }

    // =========================
    // COMPLETE TASK
    // =========================

    static void completeTask(Customer customer) {

        System.out.print("Enter task ID: ");
        int id = sc.nextInt();

        Task task = customer.findTask(id);

        if (task == null) {

            System.out.println("Task not found");

            return;
        }

        task.markCompleted();

        System.out.println("Task marked as completed");
    }

    // =========================
    // FIND CUSTOMER
    // =========================

    static Customer findCustomer(int id) {

        for (Customer customer : customers) {

            if (customer.getId() == id) {
                return customer;
            }
        }

        return null;
    }
}