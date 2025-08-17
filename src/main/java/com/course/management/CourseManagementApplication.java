package com.course.management;

import com.course.management.model.Category;
import com.course.management.model.Course;
import com.course.management.model.CourseCategory;
import com.course.management.repository.CategoryDao;
import com.course.management.repository.CourseDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class CourseManagementApplication implements CommandLineRunner {
    @Autowired
    CategoryDao categoryDao;
    @Autowired
    CourseDao courseDao;
    Scanner sc =new Scanner(System.in);
    public static void main(String[] args){
		System.out.println("Inside Main");
        SpringApplication.run(CourseManagementApplication.class, args);
		System.out.println("Application Started");
    }


    @Override
    public void run(String... args) throws Exception {
        //Save the Category

/*
        Category category=new Category();
        category.setCategoryId(5);
        category.setTitle("Tes");
        category.setDescription("Test");
        categoryDao.saveCategory(category);*/

//      Fetch Category by Using ID
//
//        System.out.println("Enter Id");
//        Category category= categoryDao.getCategoryById(sc.nextInt());
//        System.out.println(category);

        //Fetch All Categories
        /*
        List<Category> allCategories = categoryDao.getAllCategories();
        for (Category category: allCategories){
            System.out.println(category);
        }
*/
//        Udpate Category by using id
       /* System.out.println("Enter Id");
        Category category= categoryDao.getCategoryById(sc.nextInt());
        category.setDescription("Updated Description");
        categoryDao.updateCategory(category);*/

        // Delete Category
//        categoryDao.deleteCategory(5);

//        Save COurse
      /*  Course course=new Course();
        course.setCourseId(12);
        course.setName("Advance Java");
        course.setDescription("this batch is taken by Akshay");
        course.setPrice(1200.0);
        course.setCategoryId(1);

        courseDao.saveCourse(course);

        Course course3=new Course();
        course3.setCourseId(13);
        course3.setName("Automation testing");
        course3.setDescription("this batch is taken by Animesh");
        course3.setPrice(1400.0);
        course3.setCategoryId(2);

        courseDao.saveCourse(course3);

        Course course4=new Course();
        course4.setCourseId(14);
        course4.setName("AWS");
        course4.setDescription("this batch is taken by Raju");
        course4.setPrice(1500.0);
        course4.setCategoryId(3);
        courseDao.saveCourse(course4);*/

//        Delete couse
//        courseDao.deleteCourse(11);

//Print List of COurse
        /*List<Course> courseList = courseDao.fetchAllCourses();
        for (Course course:courseList){
            System.out.println(course);
        }*/

//Print the Join Table
List<CourseCategory> courseList = courseDao.fetchALlCoursesAndCategories();
        for (CourseCategory course:courseList){
            System.out.println(course);
        }
    }
}
