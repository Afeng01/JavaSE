package com.test.Day13多线程.创建方式;

public class 创建方式1 {
    public static void main(String[] args) {
        //3、创建子类对象
        Thread myThread = new MyThread();
        //4、调用start()方法，启动线程
        myThread.start();

        for (int i = 0; i < 5; i++) {
            System.out.println("主线程" + i);
        }
    }
}
// 这里出过一次错误，如果把类写在main方法里面，
// 就会导致无法解析，除非在类前面添加上一个静态的修饰。
class MyThread extends Thread{
    //1、继承Thread类
    //2、重写run()方法
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("子线程" + i);
        }
    }
}
