package leetcode;

import java.util.Arrays;

public class RotateArray189 {

	public static void main(String[] args) {
		int []n= {1,2};
		rotate((n),3);
		System.out.println(Arrays.toString(n));
	}
	static void rotate(int[] n,int k)
    {
		if(n.length!=1){
        for(int i=0;i<k;i++)
        {k=k%n.length;
            n[i]=n[n.length-k+i]+(n[n.length-k+i]=n[i])*0;
            System.out.println(Arrays.toString(n));
        }
        for(int i=0;i<k;i++)
        {k=k%n.length;
        	n[k+i]=n[n.length-k+i]+(n[n.length-k+i]=n[k+i])*0;
            System.out.println(Arrays.toString(n));
        }
		}
    }
}
