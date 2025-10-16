/*Given a sorted array containing numbers from start to end, find all missing elements in the range. 

Shape 

Input Format: 
• First line: integer n, the size of the array. 
• Second line: n integers sorted in ascending order. 
• Third line: two integers start and end. 

Shape2h 

Output Format: 
• Print all missing elements separated by spaces. 

Shape 

Constraints: 
• 1 ≤ n ≤ 100 
• 1 ≤ array[i], start, end ≤ 1000 
• start < end 

Shape 

Sample Input 1: 

5 

2 3 7 8 10 

2 10 

Sample Output 1: 

4 5 6 9 

 

Shape 

Sample Input 2: 

3 

1 2 3 

1 3 

Sample Output 2: 

Shape 

 Hint: 
• Use a loop from start to end and check if each number exists in the array. 

 */

package assisgnment;
import java.util.*;
public class Missingelements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Scanner sc=new Scanner(System.in);
    System.out.println("enter array size");
    int n=sc.nextInt();
    System.out.println("enter array elements");
    int[] a=new int[n];
    for(int i=0;i<a.length;i++) {
    	a[i]=sc.nextInt();
    }
   int start=sc.nextInt();
    int last=sc.nextInt();
    for(int i=start;i<=last;i++) {
    	int count = 0;
    	for(int j=0;j<n;j++) {
    		if(a[j]==i) {	
    			count++;
    		}
    }
    	if(count==0) {
    		System.out.print(i+" ");
    	}}}}
     
    
	


