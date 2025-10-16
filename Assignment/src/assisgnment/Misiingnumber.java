package assisgnment;
public class Misiingnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method  
        	                         
        	        int[] arr = {2,3,1,5};                                       
        	        int n = arr.length;                                    

        	        int missingNumber = -1;                        

                                                          
        	        for (int i = 1; i <= n; i++) {
        	            boolean found = false;

                                                   
        	            for (int j = 0; j < n; j++) {
        	                if (arr[j] == i) {
        	                    found = true;
        	                    break;  
        	                }
        	            }

        	            
        	            if (!found) {
        	                missingNumber = i;
        	                break;  
        	            }
        	        }

        	      
        	        System.out.println("Missing number is " + missingNumber);
        	    }
        	

	}


