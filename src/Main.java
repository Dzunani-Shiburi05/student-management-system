public class Main {
    public static void main(String[] args) {
        Subject s = new Subject("Programming", 78);
        System.out.println(s.getName() + ": " + s.getMark());
        Subject p = new Subject("Networking", 100);

        try {
            s.setMark(150);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(s.getMark()); // should still be 78.0

        try {
            p.setMark(150);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(p.getMark());


        try {
            new Subject("Networking", 120);
            System.out.println("BUG: 120 was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("120 rejected");
        }

        try {
            new Subject("", 50);
            System.out.println("BUG: empty name was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("Empty name rejected");
        }


        try {
            new Student("Test", "Person", -5, "test@example.com", "IT");
            System.out.println("BUG: age -5 was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        Student first = new Student("Thabo", "Mokoena", 20, "thabo@example.com", "IT");
        Student second = new Student("Lerato", "Dlamini", 22, "lerato@example.com", "IT");

        System.out.println(first.getStudentID());  // should be 1
        System.out.println(second.getStudentID());

        first.setAge(30);
        first.setCourse("Networking");
        System.out.println(first.getAge());    // should be 30
        System.out.println(first.getCourse());// should be Networking

        first.addSubject("Programming", 78);
        first.addSubject("Networking", 82);
        first.updateMark("programming", 90);
        first.printSubjects();

        System.out.println(GradeCalculator.highest(first.getSubjects()));
        System.out.println(GradeCalculator.lowest(first.getSubjects()));// 90.0
        System.out.println(GradeCalculator.average(first.getSubjects()));

        System.out.println(GradeCalculator.category(75));   // Distinction
        System.out.println(GradeCalculator.category(74.5)); // Pass with Merit
        System.out.println(GradeCalculator.category(50));   // Pass
        System.out.println(GradeCalculator.category(49));   // Fail

        StudentManager manager = new StudentManager();
        manager.addStudent(first);
        manager.addStudent(second);

        System.out.println(manager.getTotalStudents());           // 2
        System.out.println(manager.findById(2).getFirstName());   // Lerato
        System.out.println(manager.findById(99));                 // null


        System.out.println(manager.deleteStudent(2));    // true
        System.out.println(manager.getTotalStudents());  // 1
        System.out.println(manager.deleteStudent(99));   // false

        System.out.println(manager.searchByFirstName("thabo").size());
        System.out.println(manager.searchByCourse("networking").size());
        System.out.println(manager.searchByLastName("Nobody").isEmpty());

    }





}
