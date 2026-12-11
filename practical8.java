
class MyThread extends Thread
{
    public void run()
    {
        System.out.println("Thread using Thread class started");

        System.out.println("Thread Name: " + getName());
        System.out.println("Priority: " + getPriority());

        for(int i = 1; i <= 3; i++)
        {
            try
            {
                Thread.sleep(500);
            }
            catch(InterruptedException e)
            {
                System.out.println(e);
            }

            System.out.println(getName() + " : " + i);
        }

        System.out.println(getName() + " completed");
    }
}

class MyRunnable implements Runnable
{
    public void run()
    {
        System.out.println("Thread using Runnable interface started");

        for(int i = 1; i <= 3; i++)
        {
            try
            {
                Thread.sleep(500);
            }
            catch(InterruptedException e)
            {
                System.out.println(e);
            }

            System.out.println(Thread.currentThread().getName() + " : " + i);
        }

        System.out.println(Thread.currentThread().getName() + " completed");
    }
}

public class practical8
{
    public static void main(String args[])
    {
        System.out.println("===== THREAD DEMONSTRATION =====");

        // Creating thread using Thread class
        MyThread t1 = new MyThread();

        t1.setName("Thread-1");
        t1.setPriority(8);

        // Creating thread using Runnable interface
        MyRunnable r = new MyRunnable();

        Thread t2 = new Thread(r);

        t2.setName("Runnable-Thread");
        t2.setPriority(5);

        // Starting both threads
        t1.start();
        t2.start();

        try
        {
            t1.join();
            t2.join();
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }

        System.out.println("Main thread continues after join()");
    }
}
