package com.sms.model;

public class Stusents {
    private int id;
    private String name;
    private int age;
    private String course;

    //constructor
    public Stusents(String name, int id,int age, String course)
    {
        this.name=name;
        this.id=id;
        this.age=age;
        this.course=course;
    }
    //getter and setter method
    public int getId()
    {
        return id;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getCourse(){
        return course;
    }

    //setter method
    public void setId(int id){
        this.id=id;
    }
    public void setName(String name ){
        this.name=name ;
    }

    public void setAge(int age){
        this.age=age;
    }
    public void setCourse(String course){
        this.course=course;
    }

    //toString() method -->to display student datails


    @Override
    public String toString() {
        return "Stusents{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", course='" + course + '\'' +
                '}';
    }
}
