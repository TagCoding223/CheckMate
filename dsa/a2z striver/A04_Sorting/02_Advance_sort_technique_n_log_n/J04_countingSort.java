import java.util.Scanner;

public class J04_countingSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many elements has: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element "+(i+1)+": ");
            arr[i] = sc.nextInt();
        }

        countingSort(arr);

        System.out.print("Arr:");
        for (int i : arr) {
            System.out.print(" "+i);
        }

        sc.close();
    }

    public static void countingSort(int arr[]){
        
    }
}
