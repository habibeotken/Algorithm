 class Book {
    String bookID;
    String title;
    String author;
    int yearOfPublication;
    public Book(String book_ID,String title,String author,int yearOfPublication){
    this.author=author;
    this.bookID=book_ID;
    this.title=title;
    this.yearOfPublication=yearOfPublication;
    }

    @Override
    public String toString() {
        return "BookID: "+ bookID+", Title: "+title+", Author: "+author+", Year: "+yearOfPublication;
    }
}
