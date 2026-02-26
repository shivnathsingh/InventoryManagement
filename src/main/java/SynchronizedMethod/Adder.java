package SynchronizedMethod;

import java.util.concurrent.Callable;
import java.util.concurrent.locks.Lock;

/*
This class will do  ++ in shared varible using thread

Suppose we have taken lock and some error came in CS and not able to release the lock
to deadloack situation will come that is way take lock in try and release in finally
 */
public class Adder implements Callable<Void>  {

    public IntVal intVal;
    public Lock lc;
    public Adder(IntVal x, Lock lc)
    {
        this.intVal=x;
        this.lc=lc;
    }

    @Override
    public Void call() throws Exception {
        for(int i=1;i<=10000;i++)
        {
            try {
                //lc.lock();
                intVal.add();
//                intVal.val.incrementAndGet();

            } finally {
                //lc.unlock();
            }

        }
        return null;
    }
}
