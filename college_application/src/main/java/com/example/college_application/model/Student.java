package com.example.college_application.model;

import jakarta.persistence.*;


@Entity
public class Student {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private long id;

    @Column
    private String name;

    @Column
    private String className;

    @Column
    private boolean fullTime;

    @Column
    private int age ;

    public Student(  ){

    }

    public Student(  String name, String className  , boolean fullTime , int age   ) {

        this.name = name;
        this.className = className;
        this.fullTime= fullTime;
        this.age= age ;

    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public boolean isFullTime() {
        return fullTime;
    }

    public void setFullTime(boolean fullTime) {
        this.fullTime = fullTime;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", className='" + className + '\'' +
                ", fullTime=" + fullTime +
                ", age=" + age +
                '}';
    }
}
