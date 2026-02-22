package Synchronization;

import java.util.concurrent.Callable;

/*
This class will do  ++ in shared varible using thread
 */
public class Adder implements Callable<Void>  {

    public IntVal intVal;
    public Adder(IntVal x)
    {
        this.intVal=x;
    }

    @Override
    public Void call() throws Exception {
        for(int i=1;i<=10000;i++)
        {
            intVal.val++;
        }
        return null;
    }
}
