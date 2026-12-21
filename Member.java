public abstract class Member {
    private static int counter = 1;
    private int id;
    private String name;
    private int age;

    public Member(String name, int age) {
        this.id = counter++;
        setName(name);
        setAge(age);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Refused: name can't be empty.");
        } else {
            this.name = name.trim();
        }
    }

    public void setAge(int age) {
        if (age < 10 || age > 100) {
            System.out.println("Refused: age must be between 10 and 100.");
        } else {
            this.age = age;
        }
    }

    public boolean isValid() {
        return name != null && age != 0;
    }

    public abstract double calculateFee();
    public abstract String getType();

    public String describe() {
        return "ID: " + id + " | Name: " + name + " | Age: " + age;
    }
}
