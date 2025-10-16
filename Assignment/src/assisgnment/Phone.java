package assisgnment;

import java.util.Arrays;

public class Phone {
	

	
	    public static void main(String[] args) {
	                                                                                        // Example list of phone numbers (hardcoded)
	        String[] phoneNumbers = {
	            "914523",
	            "563210",
	            "880122"
	        };

	        for (String phoneNumber : phoneNumbers) {
	                                                                                        // Convert the phone number string to a char array (digits)
	            char[] digits = phoneNumber.toCharArray();

	                                                                                        // Sort the digits
	            Arrays.sort(digits);

	                                                                                         // Print phone number
	          System.out.println(  phoneNumber);

	                                                                                         // Print sorted digits
	            System.out.print("Sorted digits: ");
	            for (char d : digits) {
	                System.out.print(d + " ");
	            }

	                                                                                          // Calculate sum of digits at even indices (0, 2, 4, ...)
	            int sum = 0;
	            for (int i = 0; i < digits.length; i += 2) {
	                sum += digits[i] - '0';  // convert char to int
	            }

	                                                                                         // Print the sum
	            System.out.println("\nSum of digits at even places: " + sum + "\n");
	        }
	    
	}}


