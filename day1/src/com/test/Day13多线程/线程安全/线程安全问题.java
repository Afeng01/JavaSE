package com.test.Day13多线程.线程安全;

public class 线程安全问题 {
    public static void main(String[] args) {
        //创建共同账户，并定义初始余额
        Account all = new Account("共同账户", 100000);

        //创建两个线程对象，直接在传参的时候设置名字
        new MoneyThread("小明",all).start();
        new MoneyThread("小红",all).start();
    }
}
