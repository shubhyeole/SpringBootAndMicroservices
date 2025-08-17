package com.course.management.repository;

import com.course.management.model.Course;
import com.course.management.model.CourseCategory;
import com.course.management.util.CourseMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class CourseDao {
    @Autowired
    private JdbcTemplate template;
    private static final String SAVE_COURSE="INSERT INTO courses (course_id,course_name,description,price,category_id) values(?,?,?,?,?)";
    private static final String DELETE_COURSE="DELETE FROM courses where course_id=?";
    private static final String UPDATE_COURSE="UPDATE TABLE courses SET course_name=?,description=?,price=? where course_id=?";
    private static final String SHOW_ALL_COURSES="SELECT * FROM courses";
    private static final String FETCH_COURSE_NAME_AND_PRICE="SELECT course_name,price FROM courses";
    private static final String COURSE_AND_CATEGORY_JOIN="SELECT cs.course_id,cs.course_name,cs.description,cs.price,c.id,c.title,c.description " +
            "FROM courses cs INNER JOIN categories c ON cs.category_id=c.id;";

//Save COurse
    public void saveCourse(Course course){
        int row=template.update(SAVE_COURSE, course.getCourseId(),course.getName(),course.getDescription(),
                course.getPrice(), course.getCategoryId());
        if(row>0){
            System.out.println(row+"Rows Affected");
        }

    }

    public void deleteCourse(int id){
        int row=template.update(DELETE_COURSE,id);
        if(row>0){
            System.out.println(row+"Rows Affected");
        }
    }
    public String updateCourse(int id){
        return null;
    }
    public List<Course> getCourseNameAndPrice(int id){
        return template.query(FETCH_COURSE_NAME_AND_PRICE,(rs,rowNum)->{
                Course course=new Course();
                        course.setName(rs.getString(1));
                        course.setPrice(rs.getDouble(2));
            return course;
        },id);
    }
    public List<Course> fetchAllCourses(){
        List<Course> courseList = template.query(SHOW_ALL_COURSES, new CourseMapper());
        return courseList;
    }
    public List<CourseCategory> fetchALlCoursesAndCategories(){

        List<CourseCategory> list =template.query(COURSE_AND_CATEGORY_JOIN,(rs,rowNum)->{
            CourseCategory courseCategory=new CourseCategory();
            courseCategory.setCourseId(rs.getInt(1));
            courseCategory.setName(rs.getString(2));
            courseCategory.setCourseDesc(rs.getString(3));
            courseCategory.setPrice(rs.getDouble(4));
            courseCategory.setCategoryId(rs.getInt(5));
            courseCategory.setTitle(rs.getString(6));
            courseCategory.setCategoryDesc(rs.getString(7));
            return courseCategory;
        });

        return list;
    }
//    Delete Course
//update Course
//    show all Courses

}
