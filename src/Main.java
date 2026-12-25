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
    }

}
