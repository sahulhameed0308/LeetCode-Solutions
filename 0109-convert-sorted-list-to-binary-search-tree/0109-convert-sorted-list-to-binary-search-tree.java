class Solution {
    private ListNode current;
    public TreeNode sortedListToBST(ListNode head) {
        int size = getLength(head);
        current = head;
        return buildTree(0, size - 1);
    }
    private int getLength(ListNode node) {
        int length = 0;
        while (node != null) {
            length++;
            node = node.next;
        }
        return length;
    }
    private TreeNode buildTree(int left, int right) {
        if (left > right) {
            return null;
        }
        int mid = left + (right - left) / 2;
        TreeNode leftChild = buildTree(left, mid - 1);
        TreeNode root = new TreeNode(current.val);
        root.left = leftChild;
        current = current.next;
        root.right = buildTree(mid + 1, right);
        return root;
    }
}