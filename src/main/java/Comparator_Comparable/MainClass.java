package Comparator_Comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainClass {

    public static <T> T getFirst(List<T> lst)
    {
        return lst.get(0);
    }
    public static void main(String [] args)
    {
        StoreIteams st1=new StoreIteams(1,"N1",100,20);
        StoreIteams st2=new StoreIteams(5,"N5",10,30);
        StoreIteams st3=new StoreIteams(3,"N2",20,10);
        StoreIteams st4=new StoreIteams(4,"N4",500,50);
        StoreIteams st5=new StoreIteams(2,"N3",200,100);

        ArrayList<StoreIteams> lst=new ArrayList<>();
        lst.add(st1);
        lst.add(st2);
        lst.add(st3);
        lst.add(st4);
        lst.add(st5);

        System.out.println(lst);
        Collections.sort(lst);
        System.out.println(lst);

        Comparator<StoreIteams> expdatecomparator=new Comparator<StoreIteams>() {
            @Override
            public int compare(StoreIteams o1, StoreIteams o2) {
                return o1.expirydate -o2.expirydate;
            }
        };

        Collections.sort(lst,expdatecomparator);
        System.out.println(lst);


        Collections.sort(lst,new Comparator<StoreIteams>()
        {
            @Override
            public int compare(StoreIteams s1, StoreIteams s2)
            {
               return  s2.id-s1.id;
            }


        });

        System.out.println(lst);

        Collections.sort(lst,new Comparator<StoreIteams>()
        {
            @Override
            public  int compare(StoreIteams s1,StoreIteams s2)
            {
                return s1.name.compareTo(s2.name);
            }

        });
        System.out.println(lst);
        System.out.println(getFirst(lst));

        Collections.sort(lst,new PriceComparator());
        System.out.println(lst);

//        Collections.sort(lst,new Comparator<StoreIteams>()
//        {
//            @Override public int compare(StoreIteams s1, StoreIteams s2)
//            {
//                return s1.expirydate-s2.expirydate;
//            }
//        });

        Collections.sort(lst,(s1,s2)->s1.expirydate-s2.expirydate);
        System.out.println(lst);



    }
}
