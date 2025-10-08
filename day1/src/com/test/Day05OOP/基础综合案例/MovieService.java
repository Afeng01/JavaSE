package com.test.Day05OOP.基础综合案例;

import java.util.Scanner;

public class MovieService {
    private Movie[] movie; // 接收Movie类型的对象
    // 和String 名字，一样
    // 这里接的是数组

    //考虑到要把现有数据传进去，所以需要一个有参构造器
    //因为接的是数组，所以需要把类型也变成数组
    public MovieService(Movie[] movie) {
        this.movie = movie;
    }

    // 需要使用属性来接收数据，目前只会这样，
    // 后续可能会学直接传入形参中
    public void showMovie() {
        for (int i = 0; i < movie.length; i++) {
            System.out.println(movie[i].getId() + "\t" + movie[i].getName() + "\t" + movie[i].getPrice());
        }
    }

    public void findById() {
        //首先接收用户的一个输入，用来判断id是否匹配
        System.out.println("请输入要查询的电影编号：");
        Scanner sc = new Scanner(System.in);
        //上面这个只是方法，如果要调用的话，还需要下面这个
        int id = sc.nextInt();
        //有了编号之后，就来遍历电影数组，看是否有id匹配
        for (int i = 0; i < movie.length; i++) {
            //得先有个变量接到id
            Movie m = movie[i];
            if (m.getId() == id) {
                //System.out.println("编号\t名称\t价格");
                System.out.println(m.getId() + "\t" + m.getName() + "\t" + m.getPrice());
                return; //这里如果使用break跳出的话，可能不如return直接返回比较好
            }
        }
        System.out.println("没有找到该电影信息");
    }
}
