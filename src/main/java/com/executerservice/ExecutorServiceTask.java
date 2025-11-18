package com.executerservice;

import java.util.concurrent.*;

public class ExecutorServiceTask {

    //fixed number of thread
    public void fixedThreadPool(){

        ExecutorService service = Executors.newFixedThreadPool(3);

        for(int i=0;i<=5;i++){
            int taskId = i;
            service.submit(() ->{
                System.out.println("Task "+taskId+" executed Thread "+Thread.currentThread().getName());
            });
        }
        service.shutdown();
    }
    // return value from thread
    public void callableExample() throws ExecutionException, InterruptedException {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        Callable<String> task = () ->{
            String str = "this is executor service Framework";
            String length = "";
            for(String temp : str.split(" ")){

                if(temp.length()>length.length())
                    length = temp;
            }
            return length;

        };

        Future<String>future = executor.submit(task);

        System.out.println("Output : "+future.get());
        executor.shutdown();
    }
    //run task after or repeatedly
    public void SchedulerExample(){

        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        scheduler.schedule(() -> {
            System.out.println("Task executed after 5 seconds");
        }, 5, TimeUnit.SECONDS);
    }
}
