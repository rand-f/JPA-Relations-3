package com.example.schoolmanagementsystem.Service;

import com.example.schoolmanagementsystem.Api.ApiException;
import com.example.schoolmanagementsystem.DTO.TeacherDTO;
import com.example.schoolmanagementsystem.Model.Course;
import com.example.schoolmanagementsystem.Model.Student;
import com.example.schoolmanagementsystem.Model.Teacher;
import com.example.schoolmanagementsystem.Repository.CourseRepository;
import com.example.schoolmanagementsystem.Repository.StudentRepository;
import com.example.schoolmanagementsystem.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;
    private final StudentRepository studentRepository;

    public List<Course>getAllCourses(){
        return courseRepository.findAll();
    }

    public void addCourse(Course course){
        courseRepository.save(course);
    }

    public void assignTeacher(Integer teacher_id, Integer course_id){
        Teacher teacher = teacherRepository.findTeacherById(teacher_id);
        Course course = courseRepository.findCourseById(course_id);

        if(teacher==null){
            throw new ApiException("teacher not found");
        }
        if(course==null){
            throw new ApiException("course not found");
        }
        if(course.getTeacher()!=null){
            throw new ApiException("course has a teacher already");
        }

        course.setTeacher(teacher);
        courseRepository.save(course);
    }

    public void updateCourse(Integer course_id, Course course){
        Course oldCourse = courseRepository.findCourseById(course_id);

        if(oldCourse==null) {
            throw new ApiException("course not found");
        }

        oldCourse.setName(course.getName());
        oldCourse.setTeacher(course.getTeacher());

        courseRepository.save(oldCourse);
    }

    public void deleteCourse(Integer id){
        Course course = courseRepository.findCourseById(id);

        if(course==null) {
            throw new ApiException("course not found");
        }

        courseRepository.delete(course);
    }

    public void assignCourseStudent(Integer student_id, Integer course_id){
        Course course = courseRepository.findCourseById(course_id);
        Student student = studentRepository.findStudentById(student_id);

        if(course==null||student==null){
            throw new ApiException("course or student not found");
        }

        course.getStudents().add(student);
        student.getCourses().add(course);
        courseRepository.save(course);
        studentRepository.save(student);
    }


    public void unassignTeacher(Integer course_id){
        Course course= courseRepository.findCourseById(course_id);

        if(course==null){
            throw new ApiException("course not found");
        }

        if(course.getTeacher()==null){
            throw new ApiException("this course has no teacher yet");
        }

        course.setTeacher(null);
        courseRepository.save(course);
    }

    public TeacherDTO teacherName(Integer course_id){

        Course course = courseRepository.findCourseById(course_id);
        if(course==null) {
            throw new ApiException("course not found");
        }

        Teacher teacher = course.getTeacher();
        if(teacher==null){
            throw new ApiException("this course has no teacher yet");
        }

        return new TeacherDTO(teacher.getName(),course.getName());
    }


}
