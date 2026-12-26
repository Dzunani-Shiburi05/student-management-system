import java.util.ArrayList;

public class GradeCalculator {

     public static double average(ArrayList<Subject> subjects) {
         if (subjects.isEmpty()) {
             throw new IllegalArgumentException("No marks captured!!");
         }

         double total = 0;

         for (Subject subj : subjects) {
             total += subj.getMark();
         }

         return total / subjects.size();
     }

         public static double highest(ArrayList<Subject> subjects) {
             if (subjects.isEmpty()) {
                 throw new IllegalArgumentException("No marks captured!!");
             }

             double best = subjects.get(0).getMark();

             for (Subject subjMark : subjects) {
                 if (subjMark.getMark() > best){
                     best = subjMark.getMark();

                 }
                 // if this subject's mark is bigger than best...
                 //     ...save it in best
             }

             return best;
         }

    public static double lowest(ArrayList<Subject> subjects) {
        if (subjects.isEmpty()) {
            throw new IllegalArgumentException("No marks captured!!");
        }

        double low = subjects.get(0).getMark();

        for (Subject subjMark : subjects) {
            if (subjMark.getMark() < low){
                low = subjMark.getMark();

            }

        }

        return low;
    }

    public static String category(double average) {
        if (average >= 75) {
            return "Distinction";
        } else if ( average >= 60) {
            return "Pass with Merit";

        } else if (average >= 50) {
            return "Pass";
        }else{
            return "Fail";

        }
    }





         }








    // 1. public static double average(ArrayList<Subject> subjects)
    // 2. public static double highest(ArrayList<Subject> subjects)
    // 3. public static double lowest(ArrayList<Subject> subjects)
    // 4. public static String category(double average)


