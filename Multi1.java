//IMP Thread.currentThread().getName() beacause of static method we called it using class name 

public class Multi1 implements Runnable
{
    public void run()
    {
        for(int i=0; i<3; i++){
        System.out.println("Thread "+i+" from "+Thread.currentThread().getName()+" is Running");
        }
    
    }
    public static void main(String args[]){
        Multi1 m1=new Multi1();
       Thread t1 = new Thread(m1 , "IT");
       Thread t2 = new Thread(m1 , "ECE");
       Thread t3 = new Thread(m1 , "CS");
       t1.start();
       t2.start();
       t3.start();

        

        
    }
}