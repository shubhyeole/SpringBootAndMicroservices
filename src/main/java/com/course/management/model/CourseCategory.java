package com.course.management.model;

public class CourseCategory {
    private int courseId;
    private String name;
    private String courseDesc;
    private double price;
    private int categoryId;
    private String title;
    private String categoryDesc;

    public CourseCategory() {
    }

    public CourseCategory(int courseId, String name, String courseDesc, double price, int categoryId, String title, String categoryDesc) {
        this.courseId = courseId;
        this.name = name;
        this.courseDesc = courseDesc;
        this.price = price;
        this.categoryId = categoryId;
        this.title = title;
        this.categoryDesc = categoryDesc;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourseDesc() {
        return courseDesc;
    }

    public void setCourseDesc(String courseDesc) {
        this.courseDesc = courseDesc;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategoryDesc() {
        return categoryDesc;
    }

    public void setCategoryDesc(String categoryDesc) {
        this.categoryDesc = categoryDesc;
    }

    @Override
    public String toString() {
        return "CourseCategory{" +
                "courseId=" + courseId +
                ", name='" + name + '\'' +
                ", courseDesc='" + courseDesc + '\'' +
                ", price=" + price +
                ", categoryId=" + categoryId +
                ", title='" + title + '\'' +
                ", categoryDesc='" + categoryDesc + '\'' +
                '}';
    }
}
