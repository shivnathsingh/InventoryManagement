package InventoryManagement;

public class Book extends Item{
    String author;
    String publisher;
    Book(int id , String name, int price , int quantity,String author, String publisher)
    {
        super(id,name,price,quantity);
        this.author=author;
        this.publisher=publisher;
//        System.out.println(" book added "+name);
    }

    @Override
    public String toString() {
        return super.toString()+" "+this.author+" "+this.publisher;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
}
