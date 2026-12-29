import java.util.ArrayList;

public class Student {

    private static int nextStudentID = 1;

    private final int studentID;
    private String firstName;
    private String lastName;
    private int age;
    private String email;
    private String course;
    private ArrayList<Subject> subjects = new ArrayList<>();

    public Student(String firstName, String lastName, int age,
                   String email, String course) {
        setFirstName(firstName);
        setLastName(lastName);
        setAge(age);
        setEmail(email);
        setCourse(course);

        // last, so a rejected student doesn't use up an ID
        this.studentID = nextStudentID++;
    }

    public int getStudentID() { return studentID; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getAge() { return age; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }

    public void setFirstName(String firstName) {
        checkNotEmpty(firstName, "First name");
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        checkNotEmpty(lastName, "Last name");
        this.lastName = lastName;
    }

    public void setAge(int age) {
        if (age < 16 || age > 100) {
            throw new IllegalArgumentException("Invalid age.");
        }
        this.age = age;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")
                || email.indexOf(".", email.indexOf("@")) == -1) {
            throw new IllegalArgumentException("Invalid email.");
        }
        this.email = email;
    }

    public void setCourse(String course) {
        checkNotEmpty(course, "Course");
        this.course = course;
    }

    private void checkNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
    }

    public void addSubject(String name, double mark) {
        for (Subject subj : subjects) {
            if (subj.getName().equalsIgnoreCase(name)) {
                throw new IllegalArgumentException("Subject already exists.");
            }
        }
        subjects.add(new Subject(name, mark));
    }

    public void updateMark(String name, double newMark) {
        for (Subject subj : subjects) {
            if (subj.getName().equalsIgnoreCase(name)) {
                subj.setMark(newMark);
                return;
            }
        }
        throw new IllegalArgumentException("Subject not found.");
    }

    public ArrayList<Subject> getSubjects() {
        return new ArrayList<>(subjects);
    }

    public void printSubjects() {
        for (Subject subj : subjects) {
            System.out.println(subj);
        }
    }


}