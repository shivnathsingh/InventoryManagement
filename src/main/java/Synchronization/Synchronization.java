package Synchronization;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/*

This Package is created for Synchronization.Synchronization class day 88

General : To make shared variable we are creating IntVal class and pass val as object
Problem 1: We are creating 2 Thread one for adding and other for subtracting
            shared variable then will check what is the out put
            if adding 100 times and substracting 100 time then it shoulb be zero but not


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
