package h2;

public class H2_main {
    public static void main(String[] args) {
        int[] a      = new int[9];
        int   n      = 10;
        int   digits = 0;

        int inputNumber   = n;
        int arrayNumber   = 0;
        int numberCounter = 0;

        for (int i = 0; n > 0; i++, numberCounter++) {
            arrayNumber = n%10;
            a[8-i]      = arrayNumber;
            n /= 10;
        }

        System.out.print("Die Zahl "+inputNumber+" besteht aus ");
        if (numberCounter != 0) {
            digits = numberCounter;
            System.out.print(digits+" Ziffer(n)");
        } else {
            digits = 1;
            System.out.print(digits+" Ziffer");
        }


        System.out.println();
        System.out.println("Das Array 'a' ist wie folgt belegt: ");

        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i]+" ");
        }
    }
}