import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student){
        if ( student != null) {
            students.add(student);

        }
    }

    public Student findById(int id){
        for (Student student : students ){
            if (student.getStudentID()==id) {
                return student;
            }
        }
        return null;
    }

    public int getTotalStudents() {
        return students.size();
    }

    }



