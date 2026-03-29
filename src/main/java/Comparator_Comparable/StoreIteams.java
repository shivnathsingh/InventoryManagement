package Comparator_Comparable;
import java.util.Comparator;

 class StoreIteams implements Comparable<StoreIteams>{

    int id;
    String name;
    int price;
    int expirydate;
    public StoreIteams(int id, String name,int price, int expdate)
    {
        this.id=id;
        this.name=name;
        this.price=price;
        this.expirydate =expdate;
    }
    public int compareTo(StoreIteams storeIteams)
    {
        return this.name.compareTo(storeIteams.name);
    }

    public String toString()
    {
        return id+" "+name+" "+price+" "+ expirydate;
    }

}

// defining comparator for extra sorting logic

class PriceComparator implements Comparator<StoreIteams>
{
    @Override public int compare(StoreIteams s1,StoreIteams s2)
    {
        return Integer.compare(s2.price,s1.price);
    }
}




