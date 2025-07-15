package annotation_based_config;

import org.springframework.stereotype.Component;

@Component
public class Student {
    private String name;
    private int age;
    private Address address;


    public Student() {
    }

    public Student(String name, int Age, Address address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }


    public void showStudentDetails() {
        System.out.println("Student");
        System.out.println("Name: " + name);
        System.out.println("Age :" + age);
        System.out.println("Address:" + address);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }


}
