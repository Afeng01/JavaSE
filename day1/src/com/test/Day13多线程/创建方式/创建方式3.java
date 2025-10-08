package com.test.Day13多线程.创建方式;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public class 创建方式3 {
    public static void main(String[] args) {
        //3、创建Callable接口的实现类对象
        Callable mc = new MyCallable(100);//只是任务，并不是线程任务对象
        //4、把Callable对象封装成FutureTask对象
        /*
            未来任务对象的作用：
                1、FutureTask实现了Runnable接口，可以交给Thread对象处理
                2、FutureTask实现了Future接口，可以作为get()方法的返回值，代表线程执行完后的结果
         */
        FutureTask<String> ft = new FutureTask<>(mc);
        //5、创建Thread对象，并把FutureTask对象交给它
        Thread t = new Thread(ft);
        //6、调用start()方法，启动线程
        t.start();

        //7、获取线程执行完后的结果
        try {
            System.out.println(ft.get());
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}


//1、定义Callable接口的实现类
class MyCallable implements Callable<String>{//泛型的意思是call()方法的返回值类型
    //2、重写call()方法
    private int n;
    //定义变量n
    //构造器提供n的值，以便在下面计算1-n的和使用
    public MyCallable(int n) {
        this.n = n;
    }

    @Override
    public String call() throws Exception {
        //计算1-100的和
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return "1-"+n+"的和是：" + sum;
    }
}