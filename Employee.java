
    import java.util.Scanner;

    class Employee {
        private String name;
        private String id;
        private double salary;


        public Employee(String name, String id, double salary) {
            this.name = name;
            this.id = id;
            this.salary = salary;
        }


        public Employee(Employee other) {
            this.name = other.name;
            this.id = other.id;
            this.salary = other.salary;
        }


        public void setName(String name) {
            this.name = name;
        }

        public void setSalary(double salary) {
            this.salary = salary;
        }


        public void display() {
            System.out.println("Name: " + name);
            System.out.println("ID: " + id);
            System.out.println("Salary: " + salary);
            System.out.println("\n");
        }



        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);


            System.out.println("Enter employee name: ");
            String name = sc.nextLine();

            System.out.println("Enter employee ID: ");
            String id = sc.next();

            System.out.println("Enter employee salary: ");
            double salary = sc.nextDouble();


            Employee emp1 = new Employee(name, id, salary);


            Employee emp2 = new Employee(emp1);


            sc.nextLine();
            System.out.println("\nEnter new name for duplicate employee: ");
            String newName = sc.nextLine();

            System.out.println("Enter new salary for duplicate employee: ");
            double newSalary = sc.nextDouble();

            emp2.setName(newName);
            emp2.setSalary(newSalary);


            System.out.println("\nOriginal Employee Details:");
            emp1.display();

            System.out.println("Duplicate Employee Details:");
            emp2.display();

            sc.close();
        }
    }


