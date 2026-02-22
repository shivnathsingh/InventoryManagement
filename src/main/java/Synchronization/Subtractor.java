package Synchronization;

import java.util.concurrent.Callable;

public class Subtractor implements Callable<Void> {

    public IntVal intVal;
    public Subtractor(IntVal intVal)
    {
        this.intVal=intVal;
    }

    @Override
    public Void call() throws Exception {
        for(int i=1;i<=10000;i++)
        {
            intVal.val--;
        }
        return null;
    }
}
