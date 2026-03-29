package InventoryManagement;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class RecentIteam<T extends Item>{

    LinkedList<T> iteam;
    Integer Maxsize;
    RecentIteam()
    {
        iteam=new LinkedList<>();
        Maxsize=10;
    }

    public void recentView(T i)
    {
        iteam.remove(i);
        iteam.addFirst(i);
        if(iteam.size()>10)
            iteam.removeLast();
    }

    public List<T> getAllRecent()
    {
        return new ArrayList<>(iteam);
    }

}
