public class Gym {
    private Member[] members = new Member[50];
    private int count = 0;
    private ProteinShake shake = new ProteinShake("Chocolate", 80);

    public boolean addMember(Member m) {
        if (m == null || !m.isValid()) {
            System.out.println("Member NOT added because some data was invalid.");
            return false;
        }
        if (count >= 50) {
            System.out.println("Gym is full (50 members).");
            return false;
        }
        members[count] = m;
        count++;
        return true;
    }

    public void showAll() {
        if (count == 0) {
            System.out.println("No members yet.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(members[i].describe());
        }
    }

    public Member search(int id) {
        for (int i = 0; i < count; i++) {
            if (members[i].getId() == id) {
                return members[i];
            }
        }
        return null;
    }

    public Member search(String name) {
        for (int i = 0; i < count; i++) {
            if (members[i].getName().equalsIgnoreCase(name)) {
                return members[i];
            }
        }
        return null;
    }

    public void printDetails(Member m) {
        System.out.println(m.describe());
        if (m instanceof StudentMember) {
            StudentMember s = (StudentMember) m;
            System.out.println("Student university ID: " + s.getUniversityId());
        }
    }

    public void report() {
        if (count == 0) {
            System.out.println("No members yet.");
            return;
        }
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += members[i].calculateFee();
        }
        System.out.println("Members: " + count);
        System.out.println("Total fees: " + total);
        System.out.println("Average fee: " + (total / count));

        Billable[] bills = new Billable[count + 1];
        for (int i = 0; i < count; i++) {
            bills[i] = (Billable) members[i];
        }
        bills[count] = shake;
        double allBills = 0;
        for (int i = 0; i < bills.length; i++) {
            allBills += bills[i].calculateBill();
        }
        System.out.println("Total bills (members + one protein shake): " + allBills);
    }

    public void seedData() {
        addMember(new BasicMember("Ahmed", 25, 3));
        addMember(new BasicMember("Sara", 30, 6));
        addMember(new PremiumMember("Omar", 28, 8));
        addMember(new PremiumMember("Mona", 35, 4));
        addMember(new StudentMember("Youssef", 20, "U1001"));
        addMember(new StudentMember("Nour", 19, "U1002"));
    }
}
