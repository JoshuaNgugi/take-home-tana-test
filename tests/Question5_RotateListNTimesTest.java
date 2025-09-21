package tests;
import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import src.ListNode;

import src.Question5_RotateListNTimes;

public class Question5_RotateListNTimesTest {

    private ListNode buildList(String... values) {
        if (values.length == 0)
            return null;
        ListNode head = new ListNode(values[0]);
        ListNode curr = head;
        for (int i = 1; i < values.length; i++) {
            curr.next = new ListNode(values[i]);
            curr = curr.next;
        }
        return head;
    }

    private String listToString(ListNode head) {
        StringBuilder sb = new StringBuilder();
        while (head != null) {
            sb.append(head.val).append("->");
            head = head.next;
        }
        sb.append("null");
        return sb.toString();
    }

    @Test
    void testExampleScenario() {
        ListNode head = buildList("ID_A01", "ID_A02", "ID_A03", "ID_A04", "ID_A05", "ID_A06");
        ListNode result = Question5_RotateListNTimes.rotateNTimes(head, 2);
        assertEquals("ID_A05->ID_A06->ID_A01->ID_A02->ID_A03->ID_A04->null", listToString(result));
    }

    @Test
    void testSingleElement() {
        ListNode head = buildList("ID_A05");
        ListNode result = Question5_RotateListNTimes.rotateNTimes(head, 10);
        assertEquals("ID_A05->null", listToString(result));
    }

    @Test
    void testEmptyList() {
        ListNode head = buildList();
        ListNode result = Question5_RotateListNTimes.rotateNTimes(head, 2);
        assertNull(result);
    }
}
