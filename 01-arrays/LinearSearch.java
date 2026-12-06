public class LinearSearch {
    public static void main(String[] args) {
        
        int num [] = {-10,-45,-79,-20,-65};
        int Find = -65;

        for (int i=0; i<num.length; i++){

            if (Find == num[i]){

                System.out.println(i);
            }
        }

        
    }
}
