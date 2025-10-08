package com.test.Day06OOP接口.demo1接口解耦合;

//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;

//@Data
////考虑到需要在外面new一些对象，所以需要有参构造器
//@AllArgsConstructor
//@NoArgsConstructor
public class Student {
    //属性都弄成私有的即可，可以使用快捷键/lombok方法设置getset方法
    private String name;
    private String sex;
    private double score;

    public Student() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public Student(String name, String sex, double score) {
        this.name = name;
        this.sex = sex;
        this.score = score;
    }
}
