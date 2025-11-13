package p2;

public class P2_main {
    public static void main(String[] args) {
        int a = 3, b = 5, c = 6;
        double x = 1.5, y = 2.3;

        int intResult = c - a * 3;
        System.out.println("intResult = " + intResult);
         intResult = c / b;
        System.out.println("intResult = " + intResult);
         intResult = a + b / c;
        System.out.println("intResult = " + intResult);
        double doubleResult = (double) c / b;
        System.out.println("doubleResult = " + doubleResult);
         doubleResult =(double) c + a / b;
        System.out.println("doubleResult = " + doubleResult);
         doubleResult = (double) x + y * b;
        System.out.println("doubleResult = " + doubleResult);
    }
}
