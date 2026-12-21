public class BasicMember extends Member implements Billable {
    private int monthsPaid;
    private boolean monthsPaidValid;

    public BasicMember(String name, int age, int monthsPaid) {
        super(name, age);
        setMonthsPaid(monthsPaid);
    }

    public int getMonthsPaid() {
        return monthsPaid;
    }

    public void setMonthsPaid(int monthsPaid) {
        if (monthsPaid < 0) {
            System.out.println("Refused: months can't be negative.");
            monthsPaidValid = false;
        } else {
            this.monthsPaid = monthsPaid;
            monthsPaidValid = true;
        }
    }

    @Override
    public boolean isValid() {
        return super.isValid() && monthsPaidValid;
    }

    @Override
    public double calculateFee() {
        return 300 * monthsPaid;
    }

    @Override
    public String getType() {
        return "Basic";
    }

    @Override
    public double calculateBill() {
        return calculateFee();
    }

    @Override
    public String describe() {
        return super.describe() + " | " + getType() + " | Months: " + monthsPaid
                + " | Fee: " + calculateFee();
    }
}
