package com.test.Day13多线程.线程安全;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    private String Uid;
    private double money;

    public void drawMoney(double money){
        // 先拿到当前，是谁来取钱
        String name = Thread.currentThread().getName();
        if(this.money >= money){
            System.out.println("取款成功，取了" + money + "元");
            this.money -= money;//之前不能放在这里，是因为使用的是return
            System.out.println(name + "取款后，余额为" + this.money);
        }else{
            System.out.println("余额不足，取款失败");
        }
    }
}
