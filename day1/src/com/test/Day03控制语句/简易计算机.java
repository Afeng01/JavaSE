package com.test.Day03控制语句;

import java.util.Scanner;

public class 简易计算机 {
    public static void main(String[] args) {
        // 目标：制作简易计数器，可以接收用户传入数据，同时接收运算符；
        // 然后进行加减乘除的运算
        // 思路分析：
        /*
        1、接收数据，使用扫描器，接受用户传入的内容
        2、功能写在方法里面，调用方法，传入用户的内容当作参数
           同时使用 switch 进行值匹配
         */
        //这些接收数据的操作是在方法外，所以放在这里
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数字：");
        //接收用户的第一个数字，调用sc.nextDouble()方法
        double num1 = sc.nextDouble();
        System.out.println("请输入第二个数字：");
        double num2 = sc.nextDouble();
        System.out.println("请输入运算符(+ - * /)：");
        String op = sc.next();

        //调用方法
        cal(num1, num2, op);
    }

        // 简易版本计算机开发
    public static void cal(double num1, double num2, String op){
        //需要接收数据，所以有参数
        switch(op){
            case "+":
                System.out.println(num1 + num2);
                break;//如果没有break，会变成穿透
            case "-":
                System.out.println(num1 - num2);
                break;
            case "*":
                System.out.println(num1 * num2);
                break;
            case "/":
                System.out.println(num1 / num2);
                break;
            default:
                System.out.println("运算符输入错误");
        }
    }

}
