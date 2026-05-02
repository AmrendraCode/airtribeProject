package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import java.util.ArrayList;

public class CourseService {

    private ArrayList<Course> courses = new ArrayList<>();

    public void addCourse(Course course) {
        courses.add(course);
    }

    public ArrayList<Course> getAllCourses() {
        return courses;
    }
}