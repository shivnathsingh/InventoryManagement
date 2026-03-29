package InventoryManagement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Inventory<T extends Item>{

    HashMap<Integer,T> datamap;

    Inventory()
    {
        datamap=new HashMap<>();
    }

    public T get(Integer id)
    {
        return datamap.get(id);
    }


    public void add(T iteam)throws RuntimeException
    {
        try {
        if (iteam.getQuantity() < 0) {
            throw new RuntimeException("Invalid quantity 0");
        }
        if (datamap.containsKey(iteam.getId())) {
            throw new RuntimeException("Iteam already added ");
        }
    } catch (Exception e){System.out.println("Exception because of addition");
        }

        datamap.put(iteam.id,iteam);
        System.out.println("Iteam with id "+iteam.getId()+" added in inventory");
    }

    public void remove(T iteam)
    {
        datamap.remove(iteam.getId());
    }

    public List<T> getAll()
    {
        return new ArrayList<>(datamap.values());
    }


    public  static  void main(String args[])
    {
        Book book = new Book(1,"DSA",100,5,"Striver","Scaler");
        Electronic electronic = new Electronic(2,"TV",2000,3,5,"Bajaj");
        Inventory<Book> bookInventory= new Inventory<>();
        bookInventory.add(book);

        List<Book> books =bookInventory.getAll();
        System.out.println(books);
        System.out.println("At last of main");

        Book b1 = new Book(1,"DSA",100,5,"Striver","Scaler");
        Book b2 = new Book(1,"Math",300,5,"Striver","Scaler");
        Book b3 = new Book(1,"SQL ",400,5,"Striver","Scaler");
        Book b4 = new Book(1,"System Desgin ",600,5,"Striver","Scaler");

        Electronic e1 = new Electronic(2,"Fridge",2000,3,5,"Bajaj");
        Electronic e2 = new Electronic(2,"Fridge",2000,3,5,"Bajaj");
        Electronic e3 = new Electronic(2,"Fridge",2000,3,5,"Bajaj");
        Electronic e4 = new Electronic(2,"Fridge",2000,3,5,"Bajaj");
        Electronic e5 = new Electronic(2,"Fridge",2000,3,5,"Bajaj");
        Electronic e6 = new Electronic(2,"Fridge",2000,3,5,"Bajaj");
        Electronic e7 = new Electronic(2,"Fridge",2000,3,5,"Bajaj");
        Electronic e8 = new Electronic(2,"Fridge",2000,3,5,"Bajaj");


        RecentIteam recentIteam=new RecentIteam();
        recentIteam.recentView(b1);
        recentIteam.recentView(b2);
        recentIteam.recentView(b4);
        recentIteam.recentView(b3);

        System.out.println(recentIteam.iteam.size());
        List<Book> allview=recentIteam.getAllRecent();
        System.out.println(allview);
        recentIteam.recentView(e1);
        recentIteam.recentView(e2);
        recentIteam.recentView(e3);
        recentIteam.recentView(e4);
        recentIteam.recentView(e5);
        recentIteam.recentView(e6);
        recentIteam.recentView(e7);
        recentIteam.recentView(e8);
        recentIteam.recentView(e8);
        recentIteam.recentView(b4);

        List<Book> allview1=recentIteam.getAllRecent();
        System.out.println(allview1);






    }

}


