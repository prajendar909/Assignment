package assisgnment;
public class Aaabbcccdd {

	public static void main(String[] args) {
	String s="aaabbccddd";
	StringBuilder S=new StringBuilder();
	int count=1;
	 for (int i = 1; i < s.length(); i++) {
         if (s.charAt(i) == s.charAt(i-1)) {
             count++;
         } else {
             S.append(s.charAt(i - 1));
             if (count > 1) {
                 S.append(count);
             }
             count = 1;
         }
     }
	
	 S.append(s.charAt(s.length() - 1));
     if (count > 1) {
         S.append(count);
   }

    
     System.out.println("output string is "+S);
	}
}

