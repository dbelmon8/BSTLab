public class IntBST {
    private TreeNode root;

    
    public void insert(int x) {
        if (root == null) {
            root = new TreeNode(x);
            return;
        }
        TreeNode current = root;
        while (true) {
            if (x < current.item) {
                if (current.left == null) {
                    current.left = new TreeNode(x);
                    return;
                }
                current = current.left;
            } else if (x > current.item) {
                if (current.right == null) {
                    current.right = new TreeNode(x);
                    return;
                }
                current = current.right;
            } else {
                return;
            }
        }
    }

    
    public void preOrder() {
        preOrder(root);
        System.out.println();
    }

    private void preOrder(TreeNode node) {
        if (node == null) {
            return;
        }
        System.out.print(node.item + " ");
        preOrder(node.left);
        preOrder(node.right);
    }

    
    public void inOrder() {
        inOrder(root);
        System.out.println();
    }

    private void inOrder(TreeNode node) {
        if (node == null) {
            return;
        }
        inOrder(node.left);
        System.out.print(node.item + " ");
        inOrder(node.right);
    }

    
    public void postOrder() {
        postOrder(root);
        System.out.println();
    }

    private void postOrder(TreeNode node) {
        if (node == null) {
            return;
        }
        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.item + " ");
    }

   
    public boolean contains(int x) {
        TreeNode current = root;

        while (current != null) {
            if (x == current.item) {
                return true;
            } else if (x < current.item) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return false;
    }

    
    public int min() {
        if (root == null) {
            throw new IllegalStateException("empty tree");
        }

        TreeNode current = root;

        while (current.left != null) {
            current = current.left;
        }

        return current.item;
    }

    
    public int max() {
        if (root == null) {
            throw new IllegalStateException("empty tree");
        }

        TreeNode current = root;

        while (current.right != null) {
            current = current.right;
        }

        return current.item;
    }

    
    public int size() {
        return size(root);
    }

    private int size(TreeNode node) {
        if (node == null) {
            return 0;
        }

        return 1 + size(node.left) + size(node.right);
    }

    // Sum
    public int sum() {
        return sum(root);
    }

    private int sum(TreeNode node) {
        if (node == null) {
            return 0;
        }

        return node.item + sum(node.left) + sum(node.right);
    }
}
