package Generic;

import java.util.ArrayList;
import java.util.List;

public class StoreWithObject {

    List<Object> lst;

    StoreWithObject()
    {
        lst=new ArrayList<>();
    }

    public void add(Object obj)
    {
        lst.add(obj);
    }
    public Object get()
    {
        return lst;
    }


}
