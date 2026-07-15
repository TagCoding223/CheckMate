import java.util.Scanner;

public class J01_bubbleSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many elements has: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element "+(i+1)+": ");
            arr[i] = sc.nextInt();
        }

        bubbleSort(arr);

        System.out.print("Arr:");
        for (int i : arr) {
            System.out.print(" "+i);
        }

        sc.close();
    }

    public static void bubbleSort(int arr[]){
        int n = arr.length;
        boolean notSwap = true;
        for (int i = 0; i < n-1; i++) {
            notSwap = true;
            for (int j = 0; j < n-i-1; j++) {
                if (arr[j]>arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;

                    notSwap = false;
                }
            }

            if (notSwap) {
                break;
            }
        }
    }
}
