package Tree;

public class Q33_Delete_Node_BST_450 {
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null) {
            return null;
        }
        // search in the left subtree
        if(key < root.val) {
            root.left = deleteNode(root.left, key);
        }
        // search in the right subtree
        else if( key > root.val) {
            root.right = deleteNode(root.right, key);
        }

        // Node found
        else {
            // Case 1: No left child
            if(root.left == null) {
                return root.right;
            }
            // Case 2: No right child
            else if(root.right == null) {
                return root.left;
            }

            // Case 3: Two child
            // Find inorder successor
            TreeNode node = root.right;
            while(node.left != null) {
                node = node.left;
            }

            // Replace current valse
            root.val = node.val;
            // Delete the node
            root.right = deleteNode(root.right, node.val);
        }
        return root;
    }
}
