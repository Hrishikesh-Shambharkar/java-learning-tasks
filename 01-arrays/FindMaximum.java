public class FindMaximum { 

public static void main(String[] args) {

    // int add = 0;

    
    int arr [] = {-800,-3,-63,-FindMaximum2,-74,-4};
    int max = arr[0];

    // for(int i=0; i<arr.length; i++)
    //     System.out.println(arr[i]);
    // # enhanced loop(for each loop ) 
    //  for(int x : arr){
    //      System.out.println(x);
    //  }
    // # Sum of Array
        // for(int i=0; i<arr.length; i++){   
        //     add = add + arr[i];
        // }
        //  System.out.println(add);

        for (int i=1; i<arr.length; i++){ 
            
            // int i = 1: Start from index 1 because index 0 is already stored in max.

              if (max < arr[i]){
                 max = arr[i];
            }     
        }
         System.out.println(max);     
    }
}
