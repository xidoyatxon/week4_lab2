public class Graded1_test {
    public static void main(String[] args ){
        Graded1 book_1=new Graded1("pride and prejudice","Jane Austen",356);
        Graded1 book_2=new Graded1("jinoyat va jazo" ,"dostayevskiy",398);
        System.out.println("Book1:");
        System.out.println("Title:"+ book_1.getBookTitle());
        System.out.println("Author: "+ book_1.getAuthor());
        System.out.println("pages: "+book_1.getPages());
        System.out.println("is thick: "+book_1.isThick());
        System.out.println("book2:" );
        System.out.println("Title: "+book_2.getBookTitle());
        System.out.println("author: "+book_2.getAuthor());
        System.out.println("pages: "+book_2.getPages());
        System.out.println("is thick: "+book_2.isThick());
    }
}

