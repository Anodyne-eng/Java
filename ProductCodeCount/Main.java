public class Main {
  public static void main (String[] args) {
    int[] productCodes = {105, 202, 105, 310, 202, 105};
    System.out.println("Code | Count");
    System.out.println("-------------");

    for (int i = 0; i < productCodes.length; i++) {
        boolean seenBefore = false;
        for (int k = 0; k < i; k++) {
            if (productCodes[k] == productCodes[i]) {
               seenBefore = true;
               break;
             }
        }
        if (!seenBefore) {
           int frequency = 0;
           for (int j = 0; j < productCodes.length; j++) {
               if (productCodes[j] == productCodes[i]) {
                  frequency++;
               }
           }
         System.out.println(productCodes[i] + "\t|   " + frequency);
        } 
    }
  }
}