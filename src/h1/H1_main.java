package h1;

public class H1_main {
    public static void main(String[] args) {
        int[] myArray         = {1, 2, 4, 8, 16, 32, 64, 128, 45, 4, 232, 2323, 465, 256, 512, 1024, 2048};
        int[] myOriginalArray = new int[myArray.length];
        int   n               = myArray.length;

        for (int i = 0; i < n; i++)
             myOriginalArray[i] = myArray[i];

        for (int i = 0, j = n-1; i < n; i++, j--) {
            myArray[i] = myOriginalArray[j];
        }
        System.out.printf("Aus dem Array: ");
        for (int i = 0; i < n; i++) {
            System.out.printf("%6d", myOriginalArray[i]);
        }
        System.out.println();
        System.out.printf("Wird das Array:");
        for (int i = 0; i < n; i++) {
            System.out.printf("%6d", myArray[i]);
        }
    }


}