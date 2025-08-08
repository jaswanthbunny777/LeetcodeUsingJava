package MediumOnes;

public class RotateLinkedList_61 {
	public static void main(String[] args) 
	{
		
	}
	public ListNode rotateRight(ListNode head, int k) 
    {
        if(head==null || head.next==null) return head;
        int length=len(head);
        k=k%length;
        if(k==0) return head;
        int c=1;
        ListNode temp1=head;
        while(c<length-k && temp1.next!=null)
        {
            temp1=temp1.next;
        }
        ListNode t2=temp1.next;
        temp1.next=null;
        while(t2.next!=null)
        {
            t2=t2.next;
        }
        t2.next=head;
        head=t2;
        return head;

    }
    static int len(ListNode head)
    {
        int l=1;
        while(head.next!=null)
        {
            l++;
            head=head.next;
        }
        return l;
    }
}
class ListNode
{
	int data;
	ListNode next;
	ListNode(int data)
	{
		this.data=data;
		this.next=null;
	}
}