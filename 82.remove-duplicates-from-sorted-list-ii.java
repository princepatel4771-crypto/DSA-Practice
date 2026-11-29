class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        
        // Dummy node: head ke pehle ek extra node, taaki head ka case easy ho
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;   // prev = aakhri node jo result mein fix hai
        
        while(head != null) {
            // Agar current value agle node se same hai, to duplicates skip karo
            if(head.next != null && head.val == head.next.val) {
                // Saari same values ko aage tak skip karo
                while(head.next != null && head.val == head.next.val)
                    head = head.next;
                
                // prev ka next ab us value ke baad wale node ko point karega
                prev.next = head.next;
            }
            else {
                // Duplicate nahi hai, to prev ko aage badhao
                prev = prev.next;
            }
            head = head.next;
        }
        
        return dummy.next;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        
        ListNode a = build(new int[]{1,2,3,3,4,4,5});
        print(sol.deleteDuplicates(a));   // 1 -> 2 -> 5
        
        ListNode b = build(new int[]{1,1,1,2,3});
        print(sol.deleteDuplicates(b));   // 2 -> 3
    }

    static ListNode build(int[] arr) {
        ListNode dummy = new ListNode(0), cur = dummy;
        for(int v : arr) { cur.next = new ListNode(v); cur = cur.next; }
        return dummy.next;
    }

    static void print(ListNode h) {
        StringBuilder sb = new StringBuilder();
        while(h != null) { sb.append(h.val); if(h.next != null) sb.append(" -> "); h = h.next; }
        System.out.println(sb);
    }
}