public class SumOfEachRow {
    public static void main(String[] args) {
        
    int sum=0;
    int count=0;
       int num[][] = {
                        {1, 2, 3},
                        {4, 5, 6},
                        {7, 8, 9}
                     };

        for(int i=0; i<num.length; i++){

            for (int j=0; j<num[i].length; j++){
                
                sum = sum + (num[i][j]);
               
            }
             count++;
            System.out.println("Row " + count + " : " +sum);
        }
    }
}
