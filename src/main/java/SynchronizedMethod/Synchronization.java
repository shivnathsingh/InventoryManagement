package SynchronizedMethod;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/*

This is just to showcase synchronized Method

 */
public class Synchronization {

    public static void main(String []args) throws Exception
    {

        IntVal intVal=new IntVal(0);
        Lock lc=new ReentrantLock();
        ExecutorService es=Executors.newCachedThreadPool();
        Adder ad=new Adder(intVal,lc);
        Subtractor sb=new Subtractor(intVal,lc);
        Future<Void> adder=es.submit(ad);
        Future<Void> sub=es.submit(sb);
        adder.get();
        sub.get();
        System.out.println(intVal.val);
        es.shutdown();
    }
}
