
    import java.util.Scanner;

    class Mobile {
        private String brand;
        private String model;
        private double price;


        public Mobile(String brand, String model, double price) {
            this.brand = brand;
            this.model = model;
            this.price = price;
        }


        public Mobile(String brand, String model) {
            this(brand, model, 15000);
        }


        public Mobile() {
            this("Unknown", "Basic", 10000);
        }

        public void display() {
            System.out.println("Brand: " + brand);
            System.out.println("Model: " + model);
            System.out.println("Price: " + price);
            System.out.println("\n");
        }


        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);


            Mobile m1 = new Mobile();

            System.out.println("Enter the mobile 1 details:");


            System.out.println("Enter brand: ");
            String brand = sc.nextLine();

            System.out.println("Enter model: ");
            String model = sc.nextLine();

            Mobile m2 = new Mobile(brand, model);

            System.out.println("Enter the mobile 2 details:");


            System.out.println("Enter brand: ");
            String brand2 = sc.nextLine();

            System.out.println("Enter model: ");
            String model2 = sc.nextLine();

            System.out.println("Enter price: ");
            double price = sc.nextDouble();

            Mobile m3 = new Mobile(brand2, model2, price);


            System.out.println("\nMobile Details");
            m1.display();
            m2.display();
            m3.display();

            sc.close();
        }
    }


