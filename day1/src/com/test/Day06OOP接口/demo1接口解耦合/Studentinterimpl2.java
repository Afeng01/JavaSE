package com.test.Day06OOP接口.demo1接口解耦合;

public class Studentinterimpl2 implements Studentinter{
    //实现接口的话，关键字是 implements

    //考虑到如果要实现实现类中的方法，必须要有学生数据
    //所以定义一个有参构造器，以及私有成员变量
    private Student[] students;

    public Studentinterimpl2(Student[] students) {
        this.students = students;
        //有参构造器的写法
    }

    @Override
    public void AllStudents() {
    }

    @Override
    public void AverageStudents() {
    }
}
