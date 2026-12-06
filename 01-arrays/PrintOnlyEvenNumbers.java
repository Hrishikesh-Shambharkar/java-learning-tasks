public class PrintOnlyEvenNumbers {
    public static void main(String[] args) {
        
        int num[][] = {
            {2, 5, 8},
            {11, 14, 17},
            {20, 23, 26}
        };

        for (int i=0; i<num.length; i++){

            for(int j=0; j<num[i].length; j++){

                if(num[i][j] % 2 == 0){

                    System.out.print(num[i][j] + " ");
                } 
            }
            System.out.println(" ");
        }
    }
}
