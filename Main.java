import java.util.Scanner;


public class Main {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Gym gym = new Gym();
        gym.seedData();

        int choice = 0;
        while (choice != 5) {
            System.out.println("\n===== GYM MENU =====");
            System.out.println("1. Add member");
            System.out.println("2. Show all members");
            System.out.println("3. Search by ID");
            System.out.println("4. Report");
            System.out.println("5. Exit");
            choice = readInt("Choose: ");

            switch (choice) {
                case 1: addMember(gym); break;
                case 2: gym.showAll(); break;
                case 3: searchById(gym); break;
                case 4: gym.report(); break;
                case 5: System.out.println("Bye!"); break;
                default: System.out.println("Invalid choice, please enter 1-5.");
            }
        }
    }

    private static int readInt(String message) {
        System.out.print(message);
        String line = sc.nextLine();
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            System.out.println("That is not a number.");
            return -1;
        }
    }

    private static void addMember(Gym gym) {
        System.out.println("Type: 1) Basic  2) Premium  3) Student");
        int type = readInt("Choose type: ");
        if (type < 1 || type > 3) {
            System.out.println("Invalid type.");
            return;
        }

        System.out.print("Name: ");
        String name = sc.nextLine();
        int age = readInt("Age: ");

        Member m = null;
        if (type == 1) {
            int months = readInt("Months paid: ");
            m = new BasicMember(name, age, months);
        } else if (type == 2) {
            int sessions = readInt("Trainer sessions (0-30): ");
            m = new PremiumMember(name, age, sessions);
        } else {
            System.out.print("University ID: ");
            String uni = sc.nextLine();
            m = new StudentMember(name, age, uni);
        }

        if (m.isValid()) {
            if (gym.addMember(m)) {
                System.out.println("Member added. ID = " + m.getId());
            }
        } else {
            System.out.println("Member NOT added because some data was invalid.");
        }
    }

    private static void searchById(Gym gym) {
        int id = readInt("Enter ID: ");
        Member m = gym.search(id);
        if (m == null) {
            System.out.println("No member with this ID.");
        } else {
            gym.printDetails(m);
        }
    }
}
