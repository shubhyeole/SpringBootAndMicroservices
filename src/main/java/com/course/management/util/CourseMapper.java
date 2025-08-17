package com.course.management.util;

import com.course.management.model.Course;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CourseMapper implements RowMapper<Course> {
    @Override
    public Course mapRow(ResultSet rs, int rowNum) throws SQLException {
        Course course=new Course();
        course.setCourseId(rs.getInt("course_id"));
        course.setName(rs.getString(2));
        course.setDescription(rs.getString(3));
        course.setPrice(rs.getDouble(4));
        course.setCategoryId(rs.getInt(5));
        return course;
    }
}
