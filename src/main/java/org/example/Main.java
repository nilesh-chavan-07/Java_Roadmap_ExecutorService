package org.example;

import com.executerservice.ExecutorServiceTask;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorServiceTask t = new ExecutorServiceTask();
        //t.fixedThreadPool();
        //t.callableExample();
        t.SchedulerExample();
    }
}