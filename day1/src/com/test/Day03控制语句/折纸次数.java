package com.test.Day03控制语句;

public class 折纸次数 {
    public static void main(String[] args) {

        System.out.println(cal());

    }



    public static int cal() {
//    世界最高山峰珠穆朗玛峰高度是：8848.86米≠8848860毫米，
//    假如我有一张足够大的纸，它的厚度是0.1毫米。
//    请问：该纸张折叠多少次，可以折成珠穆朗玛峰的高度？
      // 思路分析
        //  1、定义变量，接收山的高度，和纸张的厚度
        //  既然有折叠多少次，所以需要用一个变量，记录折叠的次数
        double mountain = 8848860;
        double paper = 0.1;
        int count = 0;

        // 2、需要折叠，而且是未知次数，用到 while 循环
        while(paper < mountain){
            count += 1; // 每折叠一次，次数加1
            paper *= 2; // 每折叠一次，纸张的厚度翻
        }

        return count;
    }

}
