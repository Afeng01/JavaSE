package com.test.Day06OOP接口.demo1接口解耦合;

public class Studentinterimpl1 implements Studentinter{
    //实现接口的话，关键字是 implements

    private Student[] students;

    public Studentinterimpl1(Student[] students) {
        this.students = students;
        //有参构造器的写法
    }

    @Override
    public void AllStudents() {
        //数组打印信息，需要进行遍历
        for (int i = 0; i < students.length; i++) {
            Student s = students[i];
            System.out.println("姓名：" + s.getName() + ",性别：" + s.getSex() + ",成绩：" + s.getScore());
        }
    }

    @Override
    public void AverageStudents() {
        double sum = 0;
        for (int i = 0; i < students.length; i++) {
            sum += students[i].getScore();
        }
    }
}
