package h1;

public class H1_main {
    public static void main(String[] args) {
        int zone = 2;
        double price = 0.0;

        switch (zone) {
            case 5:
                price = 3.55;
                System.out.println("price = " + price);
                break;
            case 4, 3:
                price = 2.85;
                System.out.println("price = " + price);
                break;
            case 2:
                price = 2.35;
                System.out.println("price = " + price);
                break;
            case 1:
                price = 2.0;
                System.out.println("price = " + price);
                break;
            case 0:
                price = 0.0;
                System.out.println("price = " + price);
                break;
            default:
                price = 4.0;
                System.out.println("price = " + price);

        }
    }
}

