package Generic;

import java.util.ArrayList;
import java.util.List;

public class StoreWithGeneric <T>{

    List<T> lst;

    StoreWithGeneric()
    {
        lst=new ArrayList<>();
    }

    public void add(T obj)
    {
        lst.add(obj);
    }
    public List<T> get()
    {
        return lst;
    }
}
