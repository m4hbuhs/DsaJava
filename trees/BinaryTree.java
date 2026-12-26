import java.util.LinkedList;
import java.util.Queue;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

class BinaryTree {

    static int idx = -1;

    static Node buildTree(int[] preorder) {

        idx++;

        if (preorder[idx] == -1) {
            return null;
        }

        Node root = new Node(preorder[idx]);

        root.left = buildTree(preorder);  // LEFT
        root.right = buildTree(preorder); // RIGHT

        return root;
    }
    static void preOrder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }
    static void InOrder(Node root) {
        if (root == null) {
            return;
        }
        
        InOrder(root.left);
        System.out.print(root.data + " ");
        InOrder(root.right);
    }
    static void postOrder(Node root) {
        if (root == null) {
            return;
        }
        
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " ");
    }

    static void levelOrder(Node root) {
        if (root == null) {
            return;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while (!q.isEmpty()) { // or q.size() > 0
            Node curr = q.remove(); // removes and returns the front node (like front() + pop())

            if (curr == null) {
            if (!q.isEmpty()) {
                System.out.println(); // move to the next line
                q.add(null);          // add marker for the end of the next level
                continue;
            } else {
                break;                // queue is completely empty, we're done
            }
        }

            System.out.print(curr.data + " ");

            if (curr.left != null) {
                q.add(curr.left);
            }
            if (curr.right != null) {
                q.add(curr.right);
            }
        }

        System.out.println();
    }

    public static void main(String[] args) {

        int[] preorder = {1, 2, -1, -1, 3, 4, -1, -1, 5, -1, -1};

        // Node root = buildTree(preorder);

        // System.out.println(root.data);
        // System.out.println(root.left.data);
        // System.out.println(root.right.data);
        Node root = buildTree(preorder);

        preOrder(root);
        System.out.println();
        InOrder(root);
        System.out.println();
        postOrder(root);
        System.out.println();
        levelOrder(root);
    }
}