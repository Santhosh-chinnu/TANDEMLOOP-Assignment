package Assisgnment;

public class SeriesOddLenth {
	 public static void main(String[] args) {
	        int a = 5; 
	        int n = (a % 2 == 0) ? a - 1 : a; 
	        for (int i = 1; i <= n; i++) {
	            System.out.print((2 * i - 1));
	            if (i < n) {
	                System.out.print(", ");
	            }
	        }
	    }
}
