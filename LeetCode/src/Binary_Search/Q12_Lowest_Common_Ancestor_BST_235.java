package Binary_Search;
import Tree.TreeNode;

public class Q12_Lowest_Common_Ancestor_BST_235 {

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode node = new TreeNode();
        if(root.val > p.val && root.val > q.val) {
            node = lowestCommonAncestor(root.left, p, q);
        }else if(root.val < p.val && root.val < q.val) {
            node = lowestCommonAncestor(root.right, p, q);
        }else {
            return root;
        }
        return node;
    }
}
