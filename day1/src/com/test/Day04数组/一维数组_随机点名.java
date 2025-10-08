package com.test.Day04数组;

public class 一维数组_随机点名 {
    public static void main(String[] args) {
        name();
    }
    // 开发一个随机点名的方法，假设有15名学生
    // 思路分析：
    // 1、有一个数组，里面统计了所有学生的名字
    // 2、点名需要索引，所以需要随机生成索引
    // 3、索引生成的方法  

    public static void name(){
        String[] names = {"张三","李四","王五","赵六","田七","周八","吴九","郑十","钱十一","孙十二","李十三","周十四","吴十五","郑十六","钱十七"};
        //接下来生成索引
        int index = (int)(Math.random() * names.length);
        // Math.random() 生成的是0-1之间的随机小数，左闭右开
        // 乘以数组的长度，生成的是0-数组长度之间的随机小数，左闭右开
        // 强制转换成int类型，生成的是0-数组长度-1之间的随机整数，左闭右闭
        System.out.println("被点到的学生是：" + names[index]);
    }
}






















