package Tree;

public class Q30_Recover_BST_99 {

// Method: 1
    TreeNode first, middle, last, prev;

    public void recoverTree(TreeNode root) {
        TreeNode prev = new TreeNode(Integer.MIN_VALUE);
        inorder(root);

        if(first != null && last != null) {
            int t = first.val;
            first.val = last.val;
            last.val = t;
        }
        else if(first != null && middle != null) {
            int t = first.val;
            first.val = middle.val;
            middle.val = t;
        }
    }
    private void inorder(TreeNode root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        if (prev != null && (root.val < prev.val)) {
            // if this is first violation
            // 'first' and 'middle'
            if (first == null) {
                first = prev;
                middle = root;
            }
            // if this is second violation, mark this node as last
            else {
                last = root;
            }
        }
        // make this node as previous
        prev = root;
        inorder(root.right);
    }

// Method: 2

    // List<Integer> list = new ArrayList<>();
    // int j = 0;

    // public void recoverTree(TreeNode root) {
    //     convertIntoArray(root);

    //     int size = list.size();
    //     int[] arr = new int[size];

    //     for (int i = 0; i < size; i++) {
    //         arr[i] = list.get(i);
    //     }

    //     Arrays.sort(arr);
    //     arrangeNode(root, arr);
    // }
    // private void convertIntoArray(TreeNode node) {
    //     if(node == null) {
    //         return;
    //     }

    //     convertIntoArray(node.left);
    //     list.add(node.val);
    //     convertIntoArray(node.right);

    // }
    // private void arrangeNode(TreeNode node, int[] arr) {
    //     if(node == null) {
    //         return;
    //     }

    //     arrangeNode(node.left, arr);
    //     node.val = arr[j++];
    //     arrangeNode(node.right, arr);
    // }
}
