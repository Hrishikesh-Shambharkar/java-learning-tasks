public class SumOfEachColumn {
    public static void main(String[] args) {
        
        int num[][]= {
                        {1, 2, 3},
                        {4, 5, 6},
                        {7, 8, 9}
                     };
        int count = 0;
        

                        
        for (int j=0; j<num.length; j++){
            int sum = 0;
            count++; 

        for (int i=0; i<num.length; i++){
                
            sum = (num[i][j]) + sum;
               
            } 
            System.out.println("Sum of Coloumn " + count + " : " + sum);
        }    
    }
}
