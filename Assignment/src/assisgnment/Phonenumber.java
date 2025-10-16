/*You are given a list of phone numbers. For each phone number, you need to: 

Sort its digits in ascending order. 

Add the digits at even positions in the sorted sequence. 

Shape 

 Clarifications 

Sorting is done digit-wise, not by treating the whole number. 

Even positions mean index 1, 3, 5... assuming indexing starts at 0 or 1 as per clarification. Here, we'll assume indexing starts at 0, so even positions are index 0, 2, 4... 

Example: 
Input phone number → 914523 
Sorted digits → 1 2 3 4 5 9 
Even positions (index 0, 2, 4) → 1, 3, 5 
Sum → 1 + 3 + 5 = 9 

Shape 

 Sample Output 

Phone Number: 914523 

Sorted digits: 1 2 3 4 5 9  

Sum of digits at even places: 9 

 

Phone Number: 563210 

Sorted digits: 0 1 2 3 5 6  

Sum of digits at even places: 7 

 

Phone Number: 880122 

Sorted digits: 0 1 2 2 8 8  

Sum of digits at even places: 10 

Shape */

package assisgnment;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
public class Phonenumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 String[] phone= {"880122","563210","914523"};
 for(String number:phone) {
	 char[] digits=number.toCharArray();
	 Arrays.sort(digits);
	// System.out.println(digits);
	 System.out.print("Sorted digits: ");
     for (char d : digits) {
         System.out.print(d + " ");
     }
 
	 int sum=0;
	 for(int i=0;i<digits.length;i+=2) {
		 sum +=digits[i]-'0'; 
	 }
	 System.out.println("\nsum of digits at even place "+sum);
	 System.out.println();
	 sum=0;
 }   
}}

