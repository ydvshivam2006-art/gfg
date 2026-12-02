/* Structure of a Binary Tree node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    public ArrayList<Integer> boundaryTraversal(Node root) {
        ArrayList<Integer> res = new ArrayList<>();
        if (root == null) return res;
        if (!isLeaf(root)) res.add(root.data);
        addLeftBoundary(root.left, res);
        addLeaves(root, res);
        addRightBoundary(root.right, res);
        return res;
    }

    private boolean isLeaf(Node node) {
        return node.left == null && node.right == null;
    }

    private void addLeftBoundary(Node curr, ArrayList<Integer> res) {
        while (curr != null) {
            if (!isLeaf(curr)) res.add(curr.data);
            curr = (curr.left != null) ? curr.left : curr.right;
        }
    }

    private void addLeaves(Node curr, ArrayList<Integer> res) {
        if (curr == null) return;
        if (isLeaf(curr)) {
            res.add(curr.data);
            return;
        }
        addLeaves(curr.left, res);
        addLeaves(curr.right, res);
    }

    private void addRightBoundary(Node curr, ArrayList<Integer> res) {
        ArrayList<Integer> temp = new ArrayList<>();
        while (curr != null) {
            if (!isLeaf(curr)) temp.add(curr.data);
            curr = (curr.right != null) ? curr.right : curr.left;
        }
        for (int i = temp.size() - 1; i >= 0; i--) {
            res.add(temp.get(i));
        }
    }
}