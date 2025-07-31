package leetcode;
import java.util.*;
public class MoveZeroes283 {

	public static void main(String[] args) {
		//System.out.println(moveZeroes([0,1,0,3,12]));
		int n[]= {0,1,0,3,12};
		int i=0;
        int j=1;
        if(n.length == 1 || n.length == 0 ) {System.out.println(n);}
        
        while (j<n.length){
            if(n[i]==0 && n[j]!=0){
            	  n[i]=n[j]+(n[j]=n[i])*0;
            	  j++;
            	  i++;
            	  
            }
            else if(n[i]==0 && n[j]==0){
          	  j++;
            }
            else {
            	i++;j++;
            }
            
        }
        System.out.println(Arrays.toString(n));
        

	}
//	 public static int moveZeroes(int[] n) {
//	        int i=0;
//	        int j=0;
//	        if(n.length == 1 || n.length == 2 )) return n;
//	        while (j<n.length){
//	            if(n[i]==0 && n[j]!=0){
//	                int t=1;
//	            }
//	        }
//	    }
}
