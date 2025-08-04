public class Test {
    public static void main(String[] args) {
        AVLTree avlTree = new AVLTree();

        for (int i = 1; i < 10; i++) {

            Book book = new Book(String.valueOf(i), "Title " + i, "Author_" + i, 2000 + i);


            avlTree.root = avlTree.insert(avlTree.root, book);
        }


        System.out.println("Inorder traversal:");
        avlTree.inOrder();
        System.out.println("Preorder traversal: ");
        avlTree.preOrder();
        System.out.println("Postorder traversal: ");
        avlTree.postOrder();
        //searching with bookıd
        String searchID = "5";
        System.out.println("\nSearching for Book with ID " + searchID + ":");
        Book foundBook = avlTree.find(searchID);
        if (foundBook != null) {
            System.out.println("Found: " + foundBook);
        } else {
            System.out.println("Book not found.");
        }
        // Delete a book
        String deleteID = "5";
        System.out.println("\nDeleting Book with ID " + deleteID + ":");
        avlTree.root = avlTree.delete(avlTree.root, deleteID);
        // Inorder traversal after deletion
        System.out.println("\nInorder Traversal after deletion:");
        avlTree.inOrder();

        System.out.println("\nHeight of the AVL Tree: " + avlTree.getHeight());
    }
}