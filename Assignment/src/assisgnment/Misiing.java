package assisgnment;
import java.util.Scanner;

public class Misiing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

                                          
        int n = sc.nextInt();

      
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

      
        int start = sc.nextInt();
        int end = sc.nextInt();

        
        for (int i = start; i <= end; i++) {
            boolean found = false;

            
            for (int j = 0; j < n; j++) {
                if (arr[j] == i) {
                    found = true;
                    break;
                }
            }

            
            if (!found) {
                System.out.print(i + " ");
            }
        }

    
    }
}

	        