
    import java.util.Scanner;

    class LibraryBook {
        private String title;
        private double price;


        public LibraryBook() {
            this.title = "Unknown";
            this.price = 0;
        }


        public LibraryBook(String title) {
            this.title = title;
            this.price = 500;
        }


        public LibraryBook(String title, double price) {
            this.title = title;
            this.price = price;
        }


        public void displayBookInfo() {
            System.out.println("Book Title: " + title);
            System.out.println("Book Price: " + price);
            System.out.println("\n");
        }
    }

    class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);


            LibraryBook book1 = new LibraryBook();


            System.out.println("Enter the title of the second book: ");
            String titleOnly = sc.nextLine();
            LibraryBook book2 = new LibraryBook(titleOnly);


            System.out.println("Enter the title of the third book: ");
            String titleWithPrice = sc.nextLine();
            System.out.println("Enter the price of the third book: ");
            double price = sc.nextDouble();
            LibraryBook book3 = new LibraryBook(titleWithPrice, price);


            System.out.println("\nLibrary Books");
            book1.displayBookInfo();
            book2.displayBookInfo();
            book3.displayBookInfo();

            sc.close();
        }
    }


