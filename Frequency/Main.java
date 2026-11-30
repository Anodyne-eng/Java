public class Main{
  public static void main (String[] args) {
    int[] rating = {2, 1, 5, 4, 4, 3, 2, 9, 2, 10, 7, 1, 1, 2, 4, 4, 9, 10, 1, 9};
    
    System.out.println("Rating | Frequency");
     System.out.println("------------------"); 

    for (int i = 0; i < rating.length; i++) {
        boolean seenBefore = false;
        for (int k = 0; k < i; k++) {
            if (rating[i] == rating[k]) {
               seenBefore = true;
               break;
            }
        }
        if (!seenBefore) {
           int count = 0;
        for (int j = 0; j < rating.length; j++) {
            if (rating[j] == i) {
               count++;
            }
         }
         System.out.println(rating[i] + "\t|   " + count);    
               
       }
     }
   }
}
