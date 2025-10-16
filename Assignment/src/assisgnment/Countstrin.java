package assisgnment;

public class Countstrin {
	

	    public static void main(String[] args) {
	       
	        String s = "aaabbccddd";

	        StringBuilder result = new StringBuilder();
	        int count = 1;

	        for (int i = 1; i < s.length(); i++) {
	            if (s.charAt(i) == s.charAt(i - 1)) {
	                count++;
	            } else {
	                                                                                                    // Append count + char + &
	                result.append(count).append(s.charAt(i - 1)).append("&");
	                count = 1;                                                                          // Reset count for new character
	            }
	            
	        }                                                                                           // Append last group
	        result.append(count).append(s.charAt(s.length() - 1)).append("&");                                                                                           // Print the compressed string
	        System.out.println(result);  
	        
	    }
	}



