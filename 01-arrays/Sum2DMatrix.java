public class Sum2DMatrix {

    public static void main(String[] args) {
        
    // int num [][] = int new [4][4];
       int num[][] = {
        {10, 20, 30},
        {40, 50, 60},
        {70, 80, 90}
         };

        int sum = 0;
        int count = 0;


        for (int i=0; i<num.length; i++){

            for(int j=0; j<num[i].length; j++){
                
                // #for 2D mattrix
                // num[i][j]=count;
                // count ++;
                // System.out.print(num[i][j] + " "); 

                // #To Sum of array
                //   sum = sum + num[i][j];  
                
                // #To Count Total Elements In Array
                
             num[i][j] = count;
             count ++;
                    

            }  
            // System.out.println(" ");   
        } 
        // System.out.println(sum); // Sum
        System.out.println(count);
    }
}
