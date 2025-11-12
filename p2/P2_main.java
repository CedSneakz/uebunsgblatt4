package p2;

public class P2_main {
    public static void main(String[] args) {
        int a = 3, b = 5, c = 6;
        double x = 1.5, y = 2.3;
        int intResult;
        double doubleResult;

        int Aufgabe = 4;

        switch (Aufgabe) {

            case 1:
                intResult = c - a * 3;
                System.out.println(intResult);
                break;
            case 2:
                intResult = c / b;
                System.out.println(intResult);
                break;
            case 3:
                intResult = a + b / c;
                System.out.println(intResult);
                break;
            case 4:
                doubleResult = c / b;
                System.out.println(doubleResult);
                break;
            case 5:
                doubleResult = c + a / b;
                System.out.println(doubleResult);
                break;
            case 6:
                doubleResult = x + y * b;
                System.out.println(doubleResult);
                break;

            default:
                System.out.println("Keine Aufgabe gewählt");
        }
    }
}
