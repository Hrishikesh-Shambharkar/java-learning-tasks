public class FindDuplicates {
    public static void main(String[] args) {
        
        int dup [] = {2,4,6,1,7,4};

        for (int i=0; i<dup.length; i++){
            
            for(int j=i+1; j<dup.length; j++){ 
                
                // j = i + 1 makes the inner loop start from the next index.
                // This prevents comparing an element with itself.

                if (dup[i] == dup[j]){
                    System.out.println(" Duplicate value : " +dup[i]);
   
                }
            }
        }
    }
}
