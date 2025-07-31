package leetcode;

import java.util.Arrays;

public class RemoveDuplicatesFromSortedArray26 {
	public static void main(String[] args) {
		int n[]= {1,2,3};
		int i=0;int j=1;Boolean have=false;
		if(n.length==0 || n.length==1) System.out.println(Arrays.toString(n));
		//if(n.length==2) return (n[1]==n[0])? 1:2;
        while(j<n.length)
        {
            if(i==j)
            {
                i++;j++;
            }
            else if(i!=j)
            {
            	System.out.println(Arrays.toString(n));
            	Boolean found=false;
            	for(int k=0;k<i;k++)
            	{
            		if(n[k]==n[j])
            		{
            			found=true;
            		}
            	}
                if(!found)
                {
                	if(i!=0)	n[i]=n[j]+(n[j]=n[i])*0;
                	
                	j++;i++;
                	System.out.println(Arrays.toString(n));
                }
                else
                {
                	j++;
                }
            }
        }
        System.out.println(Arrays.toString(n)+""+(i));
	}
//	public static int removeDuplicates(int[] n) {
//        
//    }
}
