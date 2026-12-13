class Solution {
    public ListNode partition(ListNode head, int x) {

        // Do alag lists: "chhote" wali aur "bade/barabar" wali
        ListNode smallDummy = new ListNode(0);
        ListNode largeDummy = new ListNode(0);
        ListNode small = smallDummy;
        ListNode large = largeDummy;

        // Har node ko kisi ek list mein daalo
        while (head != null) {
            if (head.val < x) {
                small.next = head;
                small = small.next;
            } else {
                large.next = head;
                large = large.next;
            }
            head = head.next;
        }

        // Large list ka end null karo, warna cycle ban sakta hai
        large.next = null;

        // Chhoti list ke end ko badi list ke start se jod do
        small.next = largeDummy.next;

        return smallDummy.next;
    }
}