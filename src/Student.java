public class Student {
    private static int idCounter = 1;
    private final int  studentID;


    private String firstName;
    private String lastName;
    private int age;
    private String email;
    private String course;

    public Student(String firstName,String lastName , int age , String email ,String course ){
        setFirstName(firstName);
        setLastName(lastName);
        setAge(age);
        setCourse(course);
        setEmail(email);

        studentID = idCounter ;
        idCounter++;

    }

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public int getAge(){
        return age;
    }

    public String getEmail(){
        return email;
    }

    public String getCourse(){
        return course;
    }

    public int getStudentID(){
        return studentID;
    }

    private void checkNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
    }

    public void setFirstName(String firstName){
        checkNotEmpty(firstName, "First name");
        this.firstName = firstName;



    }



    public void setLastName(String lastName){
        checkNotEmpty(lastName, "Last name");


    }



    public void setAge(int age){
        if (age < 16 || age > 100){
            throw new IllegalArgumentException("Invalid age");
        }
        this.age = age;

    }

    public void setEmail(String email){
        checkNotEmpty(email,"Email");
        this.email = email;



    }

    public void setCourse(String course){
        checkNotEmpty(course,"Course");
        this.course = course;

    }
}
