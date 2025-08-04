 class AVLTree {
    public AVLNode root;

    public int height(AVLNode node) {
        if (node == null) return 0;
        else {
            int leftHeight = height(node.left);
            int rightHeight = height(node.right);
            if (leftHeight > rightHeight)
                return (leftHeight + 1);
            else return (rightHeight + 1);
        }
    }

    public int getHeight() {
        return height(root);
    }

    private int getBalance(AVLNode node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }
    private AVLNode rebalance(AVLNode node) {
        int balance = getBalance(node);

        if (balance > 1) {
            if (getBalance(node.left) < 0) {
                node.left = rotateLeft(node.left);
            }
            return rotateRight(node);
        } else if (balance < -1) {
            if (getBalance(node.right) > 0) {
                node.right = rotateRight(node.right);
            }
            return rotateLeft(node);
        }

        return node;
    }
     public Book find(String bookId) {
         AVLNode node = search(root, bookId);
         return (node != null) ? node.book : null;
     }

     public AVLNode search(AVLNode node, String bookId) {
         if (node == null) {
             return null;
         }

         int currentBookId = Integer.parseInt(node.book.toString().split(",")[0].split(":")[1].trim());
         int targetBookId = Integer.parseInt(bookId);

         if (targetBookId == currentBookId) {
             return node;
         } else if (targetBookId < currentBookId) {
             return search(node.left, bookId);
         } else {
             return search(node.right, bookId);
         }
     }


    private AVLNode rotateRight(AVLNode y) {
        AVLNode x = y.left;
        AVLNode T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    private AVLNode rotateLeft(AVLNode x) {
        AVLNode y = x.right;
        AVLNode T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }
     public AVLNode insert(AVLNode node, Book book) {
         if (node == null) {
             return new AVLNode(book);
         }


         int presentID = Integer.parseInt(node.book.toString().split(",")[0].split(":")[1].trim());
         int newBookId = Integer.parseInt(book.toString().split(",")[0].split(":")[1].trim());


         if (newBookId < presentID) {
             node.left = insert(node.left, book);
         } else if (newBookId > presentID) {
             node.right = insert(node.right, book);
         } else {
             return node;
         }

         return rebalance(node);
     }

     public AVLNode delete(AVLNode root, String bookId) {
         if (root == null) {
             return root;
         }

         int presentID = Integer.parseInt(root.book.toString().split(",")[0].split(":")[1].trim());
         int targetBookId = Integer.parseInt(bookId);

         if (targetBookId < presentID) {
             root.left = delete(root.left, bookId);
         } else if (targetBookId > presentID) {
             root.right = delete(root.right, bookId);
         } else {
             if ((root.left == null) || (root.right == null)) {
                 root = (root.left != null) ? root.left : root.right;
             } else {
                 AVLNode tmp = getMinValueNode(root.right);
                 root.book = tmp.book;
                 root.right = delete(root.right, tmp.book.toString().split(",")[0].split(":")[1].trim());
             }
         }

         return (root == null) ? root : rebalance(root);
     }
    private AVLNode getMinValueNode(AVLNode node) {
        AVLNode present = node;
        while (present.left != null)
            present = present.left;
        return present;
    }

    public void preOrder() {
        preOrder(root);
        System.out.println();
    }

    private void preOrder(AVLNode node) {
        if (node != null) {
            System.out.println(node.book + " ");
            preOrder(node.left);
            preOrder(node.right);
        }
    }

    public void inOrder() {
        inOrder(root);
        System.out.println();
    }

    private void inOrder(AVLNode node) {
        if (node != null) {
            inOrder(node.left);
            System.out.println(node.book + " ");
            inOrder(node.right);
        }
    }

    public void postOrder() {
        postOrder(root);
        System.out.println();
    }

    private void postOrder(AVLNode node) {
        if (node != null) {
            postOrder(node.left);
            postOrder(node.right);
            System.out.println(node.book + " ");
        }
    }
}