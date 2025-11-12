package p3;

public class P3_main {
    public static void main(String[] args) {


        boolean[] values = { true, false };

        System.out.println("--- Überprüfung der Ausdrücke ---");
        System.out.println("x\t\t| y\t\t| (a) !(..)\t| (b) x||true\t| (c) x&&false\t| (d) (x&&!y)||(!x)");
        System.out.println("--------------------------------------------------------------------------------------------------");

        for (boolean x : values) {
            for (boolean y : values) {
                
                boolean a = !(x != y && x == y);
                boolean b = x || true;
                boolean c = x && false;
                boolean d = (x && !y) || (!x);

                System.out.printf("%-8b\t| %-8b\t| %-8b\t| %-8b\t| %-8b\t| %-8b\n", 
                                  x, y, a, b, c, d);
            }
        }
        
        System.out.println("--------------------------------------------------------------------------------------------------");
    }

}
