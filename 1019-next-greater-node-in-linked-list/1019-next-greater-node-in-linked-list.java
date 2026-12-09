/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[] nextLargerNodes(ListNode head) {
        Stack<Integer> st=new Stack<>();
        int i=0;
        ListNode dup=head;
        while(dup!=null){
            dup=dup.next;
            i++;
        }
        int nums[]=new int[i];
        i=0;
        dup=head;
        while(dup!=null){
            nums[i]=dup.val;
            dup=dup.next;
            i++;
        }
        i=0;
        while(head!=null){
            if(st.isEmpty())st.push(i);
            else if(nums[st.peek()]>=nums[i])st.push(i);
            else{
                while(!st.isEmpty() && nums[st.peek()]<nums[i]){
                    nums[st.peek()]=nums[i];
                    st.pop();
                }
                st.push(i);
                

            }
            i++;
            head=head.next;
        }
        while(!st.isEmpty()){
            nums[st.peek()]=0;
            st.pop();
        }
        return nums;
    }
}