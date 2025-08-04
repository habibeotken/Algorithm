## 📁 File Structure

- `Book.java`: Book class with book ID, title, author, and year.
- `AVLNode.java`: Node structure used in AVL tree.
- `AVLTree.java`: AVL tree with operations (insert, delete, search, traversal).
- `Test.java`: Contains the main method for testing AVL tree functionality.


## ✅ Features

- Add, delete, and search for books using Book ID.
- Preorder, inorder, and postorder traversals.
- Automatically balanced AVL tree.
- Tree height calculation.


## 📚 Class Requirements

### Book
- `String bookID`
- `String title`
- `String author`
- `int year`

### AVLNode
- `Book book`
- `AVLNode left`
- `AVLNode right`
- `int height`

### AVLTree Methods
- `insert(Book book)`
- `delete(String bookID)`
- `search(String bookID)`
- `preOrder()`, `inOrder()`, `postOrder()`
- `find(String bookID)`
- `height()`


## 🧪 How to Run

1. Install Java JDK.
2. Open terminal in the project folder.
3. Compile all files:

```bash
javac *.java
