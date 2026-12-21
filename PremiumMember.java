public class PremiumMember extends Member implements Billable {
    private int trainerSessions;
    private boolean trainerSessionsValid;

    public PremiumMember(String name, int age, int trainerSessions) {
        super(name, age);
        setTrainerSessions(trainerSessions);
    }

    public int getTrainerSessions() { return trainerSessions; }

    public void setTrainerSessions(int trainerSessions) {
        if (trainerSessions < 0 || trainerSessions > 30) {
            System.out.println("Refused: sessions must be between 0 and 30.");
            trainerSessionsValid = false;
        } else {
            this.trainerSessions = trainerSessions;
            trainerSessionsValid = true;
        }
    }

    @Override
    public boolean isValid() {
        return super.isValid() && trainerSessionsValid;
    }

    @Override
    public double calculateFee() { return 600 + 100 * trainerSessions; }

    @Override
    public String getType() { return "Premium"; }

    @Override
    public double calculateBill() { return calculateFee(); }

    @Override
    public String describe() {
        return "[PREMIUM] ID: " + getId() + " | Name: " + getName() + " | Age: " + getAge()
                + " | Sessions: " + trainerSessions + " | Fee: " + calculateFee();
    }
}
