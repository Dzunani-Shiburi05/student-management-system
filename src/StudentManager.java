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



    public boolean deleteStudent(int id) {
        // 1. find the student
        // 2. if there isn't one, return false
        // 3. remove them and return true
        Student student =findById(id);
        if (student == null){
            return false;
        }
        students.remove(student);
        return true;
    }





}







