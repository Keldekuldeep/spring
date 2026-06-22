package com.springrest.springrest.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.springrest.springrest.entities.Course;

@Service
public class CourseServiceimpl implements CourseService {
	
	List<Course> list;
	
	public CourseServiceimpl() {
		list=new ArrayList<>();
		list.add(new Course(145,"Java Core Course","it contsians java"));
		list.add(new Course(146,"Spring boot Course","it contsians basics of SB "));

	}

	
	@Override
	public List<Course> getCourses() {
		
		return list;
	}


	@Override
	public Course getCourse(long courseId) {
		
		Course c=null;
		for(Course course:list)
		{
			if(course.getId()==courseId)
			{
				c=course;
				break;
			}
		}
		return c;
	}


	@Override
	public Course addCourse(Course course) {
		list.add(course);
		return course;
	}
	
	
	@Override
	public Course updateCourse(int id, Course updatedCourse) {

	    for (Course course : list) {
	        if (course.getId() == id) {

	            course.setTitle(updatedCourse.getTitle());
	            course.setDescription(updatedCourse.getDescription());

	            return course;
	        }
	    }

	    return null; // better: throw exception
	}


	@Override
	public int deleteCourse(int id) {
	    list.removeIf(course -> course.getId() == id);
	    return id;
	}
	
	
	
}
