class ListNode {
    String val;
    ListNode next;

    ListNode(String val) {
        this.val = val;
        this.next = null;
    }
}

public class Question5_RotateListNTimes {

    public static ListNode rotateNTimes(ListNode head, int n) {
        // Edge cases
        if (head == null || head.next == null || n == 0) {
            return head;
        }

        // Find the length of the list and get a pointer to the tail
        int length = 1; // Start length at 1 for the head node
        ListNode tail = head;

        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        // Form circular list by connecting tail to head
        tail.next = head;

        // Calculate the effective number of rotations
        int actualK = n % length;

        // If actualK == 0, break the cycle and return original head
        if (actualK == 0) {
            tail.next = null;
            return head;
        }

        // Find the new tail
        int stepsToNewTail = length - actualK;
        ListNode newTail = head;

        // Traverse to the node that will become the new tail
        for (int i = 0; i < stepsToNewTail - 1; i++) {
            newTail = newTail.next;
        }

        // Identify the new head and break the cycle
        ListNode newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }
}