public class Graded1 {
private String bookTitle;
private String author;
private int pages;
public Graded1(){
    this.author="unknown";
    this.bookTitle="unknown";
    this.pages=10;
}
public Graded1(String bookTitle,String author, int pages ){
    this.author=author;
    this.bookTitle=bookTitle;
    this.pages=pages;
}
public String getBookTitle(){
    return bookTitle;
}
public String getAuthor(){
    return author;
}
public int getPages(){
    return pages;
}
public void setBookTitle(String bookTitle){
    this.bookTitle=bookTitle;
}
public void setAuthor(String author){
    this.author=author;
}
public void setpages(int pages){
    this.pages=pages;
}
public boolean isThick(){
    return pages>500;
}

}
