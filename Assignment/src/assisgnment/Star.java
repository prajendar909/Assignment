/*Write a Java program to display a pattern from a given 3×3 matrix. 

Given the following matrix: 

1 2 3   

4 5 6   

7 8 9 

Your program should replace the elements where both the row and column indices are even with * and print the matrix. 

Expected Output: 

* 2 *  

4 * 6  

* 8 *  

Requirements: 

Use a 2D array to store the matrix. 

Traverse the matrix using nested loops. 

If both the row index and column index are even, print * otherwise, print the actual element. 

Print the matrix in a formatted way with spaces between elements. */


package assisgnment;

public class Star {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int[][] m= {{1,2,3},
    		   {4,5,6},
    		   {7,8,9} };
       for(int i=0; i<m.length;i++) {
    	   for(int j=0;j<m.length;j++) {
    		  if(m[i][j]%2==0 ) {
    			  System.out.print(m[i][j]+" ");
    		  }
    		  if(m[i][j]%2!=0) {
    		   
    		   System.out.print("*"+" "); 
    		  }}
    	   System.out.println();
       }}}
