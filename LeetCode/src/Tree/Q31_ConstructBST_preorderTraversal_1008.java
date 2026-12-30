package Tree;

public class Q31_ConstructBST_preorderTraversal_1008 {

    public TreeNode bstFromPreorder(int[] preorder) {
        TreeNode root = new TreeNode(preorder[0]);

        for (int i = 1; i < preorder.length; i++) {
            crateTree(root, preorder[i]);
        }
        return root;
    }

    private void crateTree(TreeNode node, int val) {
        if (val < node.val) { //left subtree
            if (node.left == null) {
                node.left = new TreeNode(val);
            } else {
                crateTree(node.left, val);
            }
        } else { // right subtree
            if (node.right == null) {
                node.right = new TreeNode(val);
            } else {

                crateTree(node.right, val);
            }
        }
        return;
    }
}
