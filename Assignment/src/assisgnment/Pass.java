//35 below is fail, 35 is pass, 35 to 70 is C , 70 to 85 is B, above 85 A 

package assisgnment;
import java.util.*;
public class Pass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int a=sc.nextInt();
		if(a<35) {
			System.out.println("fail");
		}
		if(a>=35 && a<=35) {
			System.out.println("pass");
		}
			if(a<70) {
				System.out.println("C");
			}
		
		if(a>70 && a<85) {
			System.out.println("B");
		}
		if(a>85) {
			System.out.println("A");
		}
	}
	

}
