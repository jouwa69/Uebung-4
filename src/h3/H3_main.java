package h3;

public class H3_main {
    public static void main(String[] args) {
        float celsiusFloat = 100.343223f;
        float fahrenheitFloat = 1.8f;
        double celsiusDouble = 100.343223;
        double fahrenheitDouble = 1.9;
        fahrenheitFloat = celsiusFloat * 9/5 + 32;
        fahrenheitDouble = celsiusDouble * 9/5 + 32;
        System.out.println("fahrenheitFloat is: " + fahrenheitFloat);
        System.out.println("fahrenheitDouble is: " + fahrenheitDouble);
    }
}
