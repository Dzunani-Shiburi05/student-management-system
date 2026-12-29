public class Subject {

    private String name;
    private double mark;

    public Subject(String name, double mark) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Subject name cannot be empty.");
        }
        this.name = name;
        setMark(mark);
    }

    public String getName() { return name; }
    public double getMark() { return mark; }

    public void setMark(double mark) {
        if (Double.isNaN(mark) || mark < 0 || mark > 100) {
            throw new IllegalArgumentException("Invalid marks.");
        }
        this.mark = mark;
    }

    @Override
    public String toString() {
        return getName() + ": " + getMark() + "%";
    }
}