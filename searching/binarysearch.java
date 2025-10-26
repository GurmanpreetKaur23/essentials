package searching;

import java.util.Scanner;

public interface binarysearch {
    public static void sort(int[] arr , int start , int end) {
        // asc
        for(int i=start ; i<=end ;i++) {
            for(int j=i+1 ; j<=end ; j++) {
                if(arr[i] > arr[j]) {
                    int temp = arr[i] ;
                    arr[i] = arr[j] ;
                    arr[j] = temp ;
                }
            }
        }
    }

    public static int bs(int[] arr , int start , int end , int target) {
        while(start <= end) {
            int mid = start + (end-start)/2 ;

            if(arr[mid] == target) return mid ;
            else if(arr[mid] < target) start = mid - 1 ;
            else end = mid + 1 ;
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int n = sc.nextInt() ;

        int[] arr = new int[n] ;

        for(int i=0 ; i<n ; i++) arr[i] = sc.nextInt() ;

        int target = sc.nextInt() ;
        sort(arr , 0 , n-1) ;
        int res = bs(arr , 0 , n-1 , target) ;
        System.out.print("target at index: " + res ) ;
    }
}
