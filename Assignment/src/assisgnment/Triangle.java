package assisgnment;

public class Triangle {
	
	    public static void main(String[] args) {
	       int n = 5;  //                                                                               You can change this to any value from 1 to 20

	        int[][] triangle = new int[n][n];                                                          // Create a 2D array for storing triangle

	        for (int i = 0; i < n; i++) {                                                              // Each row
	            for (int j = 0; j <= i; j++) {                                                          // Each column in row
	                if (j == 0 || j == i) {	
	                    triangle[i][j] = 1;                                                             // First and last elements are 1
	                } else {
	                    triangle[i][j] = triangle[i - 1][j - 1] + triangle[i - 1][j];                  // Sum of two above
	                }
	                System.out.print(triangle[i][j] + " ");
	            }
	            System.out.println();                                                                  // Move to next row
	        }
	    }
	  }

   
      

