import java.util.Scanner;

public class J02_selectionSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many elements has: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element "+(i+1)+": ");
            arr[i] = sc.nextInt();
        }

        selectionSort(arr);

        System.out.print("Arr:");
        for (int i : arr) {
            System.out.print(" "+i);
        }

        sc.close();
    }

    public static void selectionSort(int arr[]){
        int n = arr.length;
        for (int i = 0; i < n-1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if(arr[minIdx]>arr[j]){
                    minIdx = j;
                }
            }

            if (minIdx!=i) {
                int temp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = temp;
            }
        }
    }
}