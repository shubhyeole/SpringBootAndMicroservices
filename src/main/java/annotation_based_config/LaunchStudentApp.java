package annotation_based_config;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class LaunchStudentApp {
    public static void main(String[] args) {
        ApplicationContext context= new AnnotationConfigApplicationContext(JavaAnnotationConfig.class);//it aslo accespt basepackage
        Address address = context.getBean(Address.class);
        Student student = context.getBean(Student.class);

        Scanner sc=new Scanner(System.in);
        boolean status=true;
do{
    System.out.println("\n 1: Add Student \n2: Display Student \n0: Exit");
    int choice=sc.nextInt();
    switch (choice){
        case 1:
            System.out.println("Save Student Details");
            System.out.println("Enter Student Name");
            String name=sc.next();
            System.out.println("Enter Age: ");
            int age=sc.nextInt();
            System.out.println("Enter Street");
            String street=sc.next();
            System.out.println("Enter City Name");
            String cityName=sc.next();
            System.out.println("ENter the State Name");
            String state=sc.next();

            address.setStreet(street);
            address.setCity(cityName);
            address.setState(state);

            student.setName(name);
            student.setAge(age);
            student.setAddress(address);

            int currentSize = LocalDatabase.listOfStudent.size();
            LocalDatabase.listOfStudent.add(student);
            if(currentSize < LocalDatabase.listOfStudent.size()){
                System.out.println("Student save Successfully");
            }
            break;
        case 2:
            LocalDatabase.showStudents();
            break;
        default:
            System.out.println("Apllication is CLosing");
            status=false;
    }








}while (status);


    }
}
