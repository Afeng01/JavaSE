package com.test.Day06OOP接口.demo1接口解耦合;

public class test {
    public static void main(String[] args) {
        /*
        请设计一个班级学生的信息管理模块：学生的数据有：姓名、性别、成绩
        功能1：要求打印出全班学生的信息；
        功能2：要求打印出全班学生的平均成绩。
        注意！以上功能的业务实现是有多套方案的，比如：
        第1套方案：
        能打印出班级全部学生的信息；能打印班级全部学生的平均分。
        第2套方案：
        能打印出班级全部学生的信息（包含男女人数）；
        能打印班级全部学生的平均分（要求是去掉最高分、最低分）
        要求：系统可以支持灵活的切换这些实现方案

        思路分析：
        1、学生信息管理模块，所以会有学生对象，于是就有学生类
        2、需要有两套方案，所以需要有一个接口来规范这些方案
           A公司提供接口的规范思想，BC公司实现不同的方案
        3、BC公司实现接口，当作实现类
        4、准备具体的学生数据，但数据比较多，所以使用数组容器
         */
//        Student[] students = {
//                new Student("张三", "男", 99),
//                new Student("李四", "女", 88),
//                new Student("王五", "男", 77),
//                new Student("赵六", "女", 66),
//                new Student("田七", "男", 55)
//        };
        Student[] s = new Student[5];
        //给数组中的数据赋值
        s[0] = new Student("张三", "男", 99);
        s[1] = new Student("李四", "女", 88);
        s[2] = new Student("王五", "男", 77);
        s[3] = new Student("赵六", "女", 66);
        s[4] = new Student("田七", "男", 55);

        //使用解耦合方法，开始实现功能
        Studentinter s1 = new Studentinterimpl1(s);
        s1.AllStudents();
        s1.AverageStudents();
    }
}
