import java.util.*;
import java.util.stream.*;
import java.util.Comparator;

// =====================================
// PART A: SORTING EMPLOYEES USING LAMBDA EXPRESSIONS
// =====================================
class Employee {
    String name;
    int age;
    double salary;

    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return String.format("Name: %-10s | Age: %-3d | Salary: %.2f", name, age, salary);
    }
}

class EmployeeSortingDemo {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Amit", 25, 45000));
        employees.add(new Employee("Neha", 30, 55000));
        employees.add(new Employee("Ravi", 22, 40000));
        employees.add(new Employee("Priya", 27, 60000));

        System.out.println("\n--- Original List ---");
        employees.forEach(System.out::println);

        // Sort by name (alphabetically)
        employees.sort((e1, e2) -> e1.name.compareTo(e2.name));
        System.out.println("\n--- Sorted by Name ---");
        employees.forEach(System.out::println);

        // Sort by age (ascending)
        employees.sort((e1, e2) -> Integer.compare(e1.age, e2.age));
        System.out.println("\n--- Sorted by Age ---");
        employees.forEach(System.out::println);

        // Sort by salary (descending)
        employees.sort((e1, e2) -> Double.compare(e2.salary, e1.salary));
        System.out.println("\n--- Sorted by Salary (Descending) ---");
        employees.forEach(System.out::println);
    }
}

// =====================================
// PART B: FILTERING & SORTING STUDENTS USING STREAMS
// =====================================
class Student {
    String name;
    double marks;

    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return String.format("Name: %-10s | Marks: %.2f", name, marks);
    }
}

class StudentStreamDemo {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("Aarav", 82),
            new Student("Meena", 69),
            new Student("Karan", 91),
            new Student("Simran", 76),
            new Student("Tina", 58)
        );

        System.out.println("\n--- All Students ---");
        students.forEach(System.out::println);

        System.out.println("\n--- Students Scoring > 75%, Sorted by Marks ---");
        students.stream()
                .filter(s -> s.marks > 75)
                .sorted((s1, s2) -> Double.compare(s1.marks, s2.marks))
                .map(s -> s.name)
                .forEach(System.out::println);
    }
}

// =====================================
// PART C: STREAM OPERATIONS ON PRODUCT DATASET
// =====================================
class Product {
    String name;
    double price;
    String category;

    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String toString() {
        return String.format("Product: %-10s | Price: %.2f | Category: %s", name, price, category);
    }
}

class ProductStreamDemo {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product("Laptop", 85000, "Electronics"),
            new Product("Mobile", 45000, "Electronics"),
            new Product("Tablet", 35000, "Electronics"),
            new Product("Shirt", 1500, "Clothing"),
            new Product("Jeans", 2000, "Clothing"),
            new Product("Jacket", 4000, "Clothing"),
            new Product("Bread", 50, "Groceries"),
            new Product("Milk", 40, "Groceries"),
            new Product("Eggs", 70, "Groceries")
        );

        System.out.println("\n--- All Products ---");
        products.forEach(System.out::println);

        // Grouping by category
        Map<String, List<Product>> groupedByCategory =
                products.stream().collect(Collectors.groupingBy(p -> p.category));
        System.out.println("\n--- Products Grouped by Category ---");
        groupedByCategory.forEach((cat, prodList) -> {
            System.out.println(cat + ":");
            prodList.forEach(p -> System.out.println("   " + p));
        });

        // Finding most expensive product in each category
        Map<String, Optional<Product>> maxByCategory =
                products.stream().collect(Collectors.groupingBy(
                        p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
                ));
        System.out.println("\n--- Most Expensive Product in Each Category ---");
        maxByCategory.forEach((cat, prod) -> System.out.println(cat + " -> " + prod.get().name + " (₹" + prod.get().price + ")"));

        // Average price of all products
        double avgPrice = products.stream().collect(Collectors.averagingDouble(p -> p.price));
        System.out.println("\nAverage Price of All Products: ₹" + avgPrice);
    }
}
