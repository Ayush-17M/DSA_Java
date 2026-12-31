package Tree;

import java.util.Stack;

public class Q32_BST_Iterator {

    class BSTIterator {

        Stack<TreeNode> st;

        public BSTIterator(TreeNode root) {
            st = new Stack<>();
            addNode(root); // add all left node in stack
        }

        public int next() {
            TreeNode node = st.pop();
            addNode(node.right); // if right node are exist then add in stack

            return node.val;
        }

        public boolean hasNext() {
            return st.size() != 0; // return true or false
        }

        private void addNode(TreeNode node) { // add the node into stack
            while (node != null) {
                st.push(node);
                node = node.left;
            }
        }
    }
}
