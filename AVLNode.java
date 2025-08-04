 class AVLNode {
    Book book;
    AVLNode left, right;
    int height;
    public AVLNode(Book book) {
        this.book=book;
        this.right=null;
        this.left=null;
        this.height=1;

    }
}
