/*Implement Lower Bound
10 Marks
Given a sorted array arr[] and an integer target x, find the index of the first element 
that is greater than or equal to x. If no such element exists, return the size of the 
array. Implement the solution using binary search.*/



import java.util.Scanner;

public class Main {

    static int lowerBound(int arr[], int x) {
        int low = 0;
        int high = arr.length - 1;
        int ans = arr.length; // Default if no element >= x

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] >= x) {
                ans = mid;      // Possible answer
                high = mid - 1; // Search on left side
            } else {
                low = mid + 1;  // Search on right side
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter sorted array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target x: ");
        int x = sc.nextInt();

        int index = lowerBound(arr, x);

        System.out.println("Lower Bound Index = " + index);

        sc.close();
    }
}