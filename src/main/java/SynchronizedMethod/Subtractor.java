package SynchronizedMethod;

import java.util.concurrent.Callable;
import java.util.concurrent.locks.Lock;

public class Subtractor implements Callable<Void> {

    public IntVal intVal;
    public Lock lc;
    public Subtractor(IntVal intVal, Lock lc)
    {
        this.intVal=intVal;
        this.lc=lc;
    }

    @Override
    public Void call() throws Exception {
        for(int i=1;i<=10000;i++)
        {
            try{
                //lc.lock();
                intVal.sub();
//                intVal.val.decrementAndGet();
            }

            finally{
               // lc.unlock();
        }

        }
        return null;
    }
}
