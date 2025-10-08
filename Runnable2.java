import java.lang.*;
class Myrunnable2 implements Runnable{
public void run(){
System.out.println("Thread is running...");

}
}

public class Runnable2{

public static void main(String args[])
{
Myrunnable2 runnable = new Myrunnable2();
Thread t1 = new Thread (runnable);
Thread t2 = new Thread (runnable);
Thread t3 = new Thread (runnable);
t1.start();
t2.start();
t3.start();
}
}
