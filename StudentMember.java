public class StudentMember extends Member implements Billable {
    private String universityId;

    public StudentMember(String name, int age, String universityId) {
        super(name, age);
        setUniversityId(universityId);
    }

    public String getUniversityId() { return universityId; }

    public void setUniversityId(String universityId) {
        if (universityId == null || universityId.trim().isEmpty()) {
            System.out.println("Refused: university ID can't be empty.");
        } else {
            this.universityId = universityId.trim();
        }
    }

    @Override
    public boolean isValid() {
        return super.isValid() && universityId != null;
    }

    @Override
    public double calculateFee() { return 200; }

    @Override
    public String getType() { return "Student"; }

    @Override
    public double calculateBill() { return calculateFee(); }

    @Override
    public String describe() {
        return "[STUDENT] ID: " + getId() + " | Name: " + getName() + " | Age: " + getAge()
                + " | Uni ID: " + universityId + " | Fee: " + calculateFee();
    }
}
