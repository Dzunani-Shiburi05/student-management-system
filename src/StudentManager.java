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

    public ArrayList<Student> getStudents() {
        return new ArrayList<>(students);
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

    public ArrayList<Student> searchByFirstName(String firstName) {
        ArrayList<Student> results = new ArrayList<>();

        for (Student student : students) {
            if(student.getFirstName().equalsIgnoreCase(firstName)) {
                results.add(student);
            }
        }
        return results;
    }

    public ArrayList<Student> searchByLastName(String lastName){
        ArrayList<Student> results = new ArrayList<>();

        for (Student student : students){
            if( student.getLastName().equalsIgnoreCase(lastName)){
                results.add(student);
            }
        }
        return results;

    }

    public ArrayList<Student> searchByCourse(String course){
        ArrayList<Student> results = new ArrayList<>();

        for(Student student : students){
            if(student.getCourse().equalsIgnoreCase(course)){
                results.add(student);
            }
        }
        return results;


    }

    public ArrayList<Student> getStudentsSortedBySurname() {

        ArrayList<Student> sortedStudents = getStudents();

        sortedStudents.sort((student1, student2) ->
                student1.getLastName().compareToIgnoreCase(student2.getLastName()));

        return sortedStudents;
    }







}