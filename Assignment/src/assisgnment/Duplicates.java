package assisgnment;
import java.util.*;
public class Duplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("enter array size");
     int n=sc.nextInt();
     System.out.println("enter array elements");
     int[] a=new int[n];
     for(int i=0;i<a.length;i++) {
    	 a[i]=sc.nextInt();
     }
    for(int i=0;i<a.length;i++) {
    	int count=0;
    	for(int j=0;j<i;j++) {
    		if(a[i]==a[j]) {
    			count++;
    		}
    	}
    	if(count==0) {
    		System.out.print(a[i]+" ");
    	}
    }
 } 
	}


