package com.example.demo;

public class Student {

    int id;
    String name;
    Result res;

    public Student() {
    }

    public Student(int id, String name, Result res) {
        this.id = id;
        this.name = name;
        this.res = res;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Result getRes() {
        return res;
    }

    public void setRes(Result res) {
        this.res = res;
    }

    @Override
    public String toString() {
        return "Student{"
                + "id=" + id
                + ", name='" + name + '\''
                + ",  m1=" + res.getM1()
                + ", m2=" + res.getM2()
                + ",  m3=" + res.getM3()
                + ",  m4=" + res.getM4()
                + ",  m5=" + res.getM5()
                + ", res=" + res.getTotal()
                + ", grade='" + res.getGrade() + '\''
                + '}';
    }

    public String toString1() {
        return "Student{"
                + "id=" + id
                + ", name='" + name + '\''
                + '}';
    }

}
