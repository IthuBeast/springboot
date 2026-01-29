package com.demo.FinDemy.service;

import com.demo.FinDemy.beans.Course;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseService {
    List<Course> getAllCourses();

}
