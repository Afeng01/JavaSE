package com.test.Day13多线程.线程安全;

public class MoneyThread extends Thread{
    private Account acc;
    // 设计线程类：创建小明和小红两个线程，
    // 模拟小明和小红同时去同一个账户取款10万。

    // 因为需要在传参的时候设置名字，所以需要有一个有参构造器
        public MoneyThread(String name, Account account) {
        // 考虑到二者都需要对共同的账户进行操作，所以在线程中
        // 还需要传入账户参数
        super(name);
        this.acc = account;
        // 因为把账户传入进来，所以需要把账户定义成成员变量
    }

    @Override
    public void run() {
        // 这里start之后，直接跑到这里，于是需要调用对账户的操作
        // 而数据在哪个类里面，就对哪个类进行操作
        acc.drawMoney(100000);
        // 调用drawMoney方法，表示取钱，取10万
    }
}
