package h2;

public class H2_main {
    public static void main(String[] args) {
        boolean x, y, a, b, c;
        x = true;
        y = true;
        a = true;
        b = true;
        c = true;
        int input = 11;
        if (input > 9) x = true;
        else x = false;
        if (input == 11 || input == 1) y = true;
        else y = false;
        if (x && y) a = true;
        else a = false;
        if (x || (!x && y)) b = true;
        else b = false;
        if (y) c = false;
        else  c = true;
        System.out.println("a = " + a + " b = " + b + " c = " + c + " x = " + x + " y = " + y + " input = " + input);
    }
}

