import java.util.Scanner;

public class WaterBillCalculator {

    static Scanner sc = new Scanner(System.in);

    static String[] customerNames = new String[5];
    static int[] units = new int[5];

    static int calculateBill(int unit) {

        if (unit <= 100) {
            return unit * 2;
        } else if (unit <= 200) {
            return unit * 3;
        } else {
            return unit * 5;
        }
    }

    static void validateName(String name) throws Exception {

        if (name.trim().isEmpty()) {
            throw new Exception("Name cannot be empty!");
        }
    }

    public static void main(String[] args) {

        int count = 0;
        int choice;

        try {

            do {

                System.out.println("\n===== WATER BILL CALCULATOR =====");
                System.out.println("1. Add Customer");
                System.out.println("2. Calculate Bill");
                System.out.println("3. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:

                        if (count < 5) {

                            System.out.print("Enter Customer Name: ");
                            String name = sc.nextLine();

                            validateName(name);

                            System.out.print("Enter Water Units: ");
                            int unit = sc.nextInt();

                            if (unit >= 0) {

                                customerNames[count] = name;
                                units[count] = unit;

                                count++;

                                System.out.println("Customer Added!");

                            } else {
                                System.out.println("Invalid Units!");
                            }

                        } else {
                            System.out.println("Customer Limit Reached!");
                        }

                        break;

                    case 2:

                        if (count == 0) {
                            System.out.println("No Customer Found!");
                        }

                        for (int i = 0; i < count; i++) {

                            int bill = calculateBill(units[i]);

                            System.out.println("\nCustomer: " + customerNames[i]);
                            System.out.println("Units: " + units[i]);
                            System.out.println("Water Bill: Rs." + bill);
                        }

                        break;

                    case 3:

                        System.out.println("Thank You!");
                        break;

                    default:

                        System.out.println("Invalid Choice!");
                }

            } while (choice != 3);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            sc.close();
            System.out.println("Program Closed!");
        }
    }
}