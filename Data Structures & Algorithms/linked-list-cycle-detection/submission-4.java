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
    public boolean hasCycle(ListNode head) {
        //Check if the cycyke is there in LL
        //Data Structure - HashSet
        HashSet<ListNode> set = new HashSet<>();
        ListNode temp = head;
        while(temp != null){
            if(set.contains(temp)){
                return true;
            }else{
                set.add(temp); 
            }
            temp = temp.next;
        }
   return false;
    }
}











    // HashSet<ListNode> set = new HashSet<>();
    //    ListNode curr = head;
    //    while(curr !=null){
    //     if(set.contains(curr)){
    //        return true;
    //     } set.add(curr);
    //         curr = curr.next;
    //    }
