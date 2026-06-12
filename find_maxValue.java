public class find_maxValue {
    public static void main(String[] args) {

        int arr[] = {3,2,-5,21,15};

        int n = arr.length;
        int maxValue = arr[0];

        for(int i=0; i<=n-1; i++) {
            if(arr[i] > maxValue) {
                maxValue = arr[i];
            }
        }
        System.out.println(maxValue);
    }
}