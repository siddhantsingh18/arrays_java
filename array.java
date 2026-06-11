public class array {

  public static void main(String[] args) {

      //declaration
      int arr[];

      //allocation
      arr = new int[5];

      //initialization
      int brr[] = {10, 20, 30};

      //Accessing the elements of an array using loop
      int n = brr.length;
      for(int index=0; index<=n-1; index++) {
          System.out.println(brr[index]);
      }
      System.out.println();

      //Accessing the element of an array using for each loop
      for(int i : brr) {
          System.out.println(i);
      }

      //Accessing the element at specific index
      System.out.println("Value at 0 index is " + brr[0]);
      }
}