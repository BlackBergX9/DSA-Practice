public class BinarySearchTree {
    public static void main(String[] args) {

        BinaryTree tree = new BinaryTree();

        tree.insert(8);
        tree.insert(7);
        tree.insert(12);
        tree.insert(15);
        tree.insert(2);
        tree.insert(5);

        System.out.println(tree.inOrder());

    }

    private static class BinaryTree
    {
        private static class Node
        {
            int data;

            // Node parent;

            Node left;
            Node right;

            public Node(int data) {
                
                this.data = data;
                // this.parent = null;
                // this.left = null;
                // this.right = null;
            }


            @Override
            public String toString() {
                return ""+data;
            }
            
        }


        Node root = null;


        public int insert(int value) {
            
            root = insertRec(root, value);

            return value;
        }

        private Node insertRec(Node node, int value)
        {
            if(node == null)
            {
                node = new Node(value);
            }
            else if(value < node.data)
            {
                node.left = insertRec(node.left, value);
            }
            else if(value > node.data)
            {
                node.right = insertRec(node.right, value);
            }
                           

            return node;
        }

        /* 
            Tree Traversal:-
                - Inorder
                - Preorder
                - Postorder
        */
        public String inOrder()
        {
            return inOrderRec(root)
                 . trim()
                 . replace(" ",", ");

            // return str;
        }

        public String preOrder()
        {
            return preOrderRec(root)
                 . trim()
                 . replace(" ",", ");

            // return str;
        }

        public String postOrder()
        {
            return postOrderRec(root)
                 . trim()
                 . replace(" ",", ");

            // return str;
        }

        private String inOrderRec(Node node) {

            String str = "";

            if (node == null) {
                return "";
            }

            str += inOrderRec(node.left)
                 + node.data + " "
                 + inOrderRec(node.right);

            return str;

        }

        private String preOrderRec(Node node) {

            String str = "";

            if (node == null) {
                return "";
            }

            str += node.data + " "
                 + preOrderRec(node.left)
                 + preOrderRec(node.right);

            return str;

        }

        private String postOrderRec(Node node) {

            String str = "";

            if (node == null) {
                return "";
            }

            str += postOrderRec(node.left)
                 + postOrderRec(node.right)
                 + node.data + " ";

            return str;

        }

        
    }
}
