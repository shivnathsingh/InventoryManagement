package Generic;

import java.util.ArrayList;
import java.util.List;

public class StoreBox {

    public static void main(String str[])
    {
        List<Object> lst=new ArrayList<Object>();
        lst.add(10);
        lst.add(20);
        lst.add("Shivnath");

        List<String> lstgerneric=new ArrayList<>();
        lstgerneric.add("Shivnath");
       //  lstgerneric.add(10); this is type of generic

        String name=(String) lst.get(2);
        System.out.println(name);

//        System.out.println(lst);
        for(Object obj:lst)
        {
//            String s=(String) obj;--- > Problem in this line : Exception in thread "main" java.lang.ClassCastException: class java.lang.Integer cannot be cast to class java.lang.String (java.lang.Integer and java.lang.String are in module java.base of loader 'bootstrap') at Generic.StoreBox.main(StoreBox.java:18)
//            System.out.println(s);
        }

        /*
        With Other call same understing



         */

        StoreWithObject swo=new StoreWithObject();
        swo.add(10);
        swo.add("Shivnath");

        StoreWithGeneric<Integer> swg=new StoreWithGeneric<>();
        swg.add(10);
        swg.add(100);

        // in SWG we can not even insert String because declared as type of Integer

        // swg.add(10.9);   //this is also giving complile time error
        swo.add(10.9);  // working no issue

        System.out.println(swo.get());
        System.out.println(swg.get());
        StoreWithGeneric<Number> swg1=new StoreWithGeneric<>();
        swg1.add(10.9);   // this is working because all child of Number class we can take here
        swg1.add(10);
        swg1.add(0.32323);
        System.out.println(swg1.get());


        List<Animal> animals=new ArrayList<>();
        Animal animal=new Animal("Dogs ");
        Dog d1= new Dog("D1",4);
       A a1= new A("d2",5,d1);

        animals.add(animal);
        animals.add(d1);
        animals.add(d1);

        for(Animal animal1:animals)
        {
            animal1.printAnimalName();
        }












    }
}
