import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            Class.forName("org.postgresql.Driver");

            System.out.println("=== РОБОТА З БАЗОЮ ДАНИХ COMPANY ===\n");

            DatabaseConnector.createDatabase();
            DatabaseConnector.createTable();

            EmployeeDAO employeeDAO = new EmployeeDAO();

            System.out.println("1. ДОДАВАННЯ СПІВРОБІТНИКІВ:");
            Employee emp1 = new Employee("Іван Петренко", 30, "Менеджер", 50000.0);
            Employee emp2 = new Employee("Марія Іваненко", 25, "Розробник", 45000.0);
            Employee emp3 = new Employee("Петро Сидоренко", 35, "Аналітик", 48000.0);

            System.out.println("Додано співробітника 1: " + employeeDAO.addEmployee(emp1));
            System.out.println("Додано співробітника 2: " + employeeDAO.addEmployee(emp2));
            System.out.println("Додано співробітника 3: " + employeeDAO.addEmployee(emp3));

            System.out.println("\n2. ВСІ СПІВРОБІТНИКИ:");
            List<Employee> allEmployees = employeeDAO.getAllEmployees();
            allEmployees.forEach(System.out::println);

            System.out.println("\n3. ОНОВЛЕННЯ СПІВРОБІТНИКА:");
            Employee empToUpdate = employeeDAO.getEmployeeById(2);
            if (empToUpdate != null) {
                empToUpdate.setSalary(47000.0);
                empToUpdate.setPosition("Старший розробник");
                System.out.println("Оновлено співробітника: " + employeeDAO.updateEmployee(empToUpdate));
                System.out.println("Оновлені дані: " + employeeDAO.getEmployeeById(2));
            }

            System.out.println("\n4. СПІВРОБІТНИКИ ЗА ПОСАДОЮ 'Розробник':");
            List<Employee> developers = employeeDAO.getEmployeesByPosition("Розробник");
            developers.forEach(System.out::println);

            System.out.println("\n5. ВИДАЛЕННЯ СПІВРОБІТНИКА:");
            System.out.println("Видалено співробітника з ID=3: " + employeeDAO.deleteEmployee(3));

            System.out.println("\n6. ПЕРЕВІРКА ПІСЛЯ ВИДАЛЕННЯ:");
            allEmployees = employeeDAO.getAllEmployees();
            allEmployees.forEach(System.out::println);

            System.out.println("\n=== ВСІ ОПЕРАЦІЇ УСПІШНО ВИКОНАНІ ===");

        } catch (ClassNotFoundException e) {
            System.out.println("Драйвер PostgreSQL не знайдено: " + e.getMessage());
        }
    }
}
