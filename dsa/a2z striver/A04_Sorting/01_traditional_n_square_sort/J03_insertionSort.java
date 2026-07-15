import java.util.Scanner;

public class J03_insertionSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many elements has: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element "+(i+1)+": ");
            arr[i] = sc.nextInt();
        }

        insertionSort(arr);

        System.out.print("Arr:");
        for (int i : arr) {
            System.out.print(" "+i);
        }

        sc.close();
    }

    public static void insertionSort(int arr[]){
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int j = i-1;
            int currInsertVal = arr[i];

            while(j>=0){
                if(arr[j]>currInsertVal){
                    arr[j+1] = arr[j];
                }else{
                    break;
                }
                j--;
            }

            arr[j+1] = currInsertVal;
        }
    }
}
