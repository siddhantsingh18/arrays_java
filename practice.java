import java.util.*;

public class practice {
    public static void main(String[] args) {

        // PRODUCT OF ALL ELEMENTS OF AN ARRAY
        int arr[] = {10,20};
        int ans = 1;
        int n = arr.length;

        for(int i =0; i<=n-1; i++) {
            int value = arr[i];
            ans = ans * value;
        }
        System.out.println(ans);

          // SUM OF ALL ELEMENTS OF AN ARRAY
//        int arr[] = {10,20,30};
//        int sum = 0;
//        int n = arr.length;
//
//        for(int i =0; i<=n-1;i++) {
//            int value = arr[i];
//            sum = sum + value;
//        }
//        System.out.println(sum);


         // PRINT ALL ELEMENTS OF AN ARRAY
//        int arr[] = {10,20,30};
//
//        int n = arr.length;
//        for(int i =0; i<=n-1; i++) {
//            System.out.println(arr[i]);
//        }
    }
}