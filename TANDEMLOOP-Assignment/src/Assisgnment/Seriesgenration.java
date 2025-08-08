package Assisgnment;

public class Seriesgenration {
    public static void main(String[] args) {
        int a = 4; 
        for (int i = 1; i <= a; i++) {
            System.out.print((2 * i - 1));
            if (i < a) {
                System.out.print(", ");
            }
        }
    }
}