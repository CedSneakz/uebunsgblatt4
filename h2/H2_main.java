package h2;

public class H2_main {
    public static void main(String[] args) {

        boolean x, y, a, b, c;
        int input = 7;
        x = (input == 10 || input == 11);
        y = (input == 11 || input == 1);
        a = x && y;
        b = x || (x != y);
        c = !y;
    }
}