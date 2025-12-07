package com.example.schoolmanagementsystem.Service;

import com.example.schoolmanagementsystem.Api.ApiException;
import com.example.schoolmanagementsystem.Model.Course;
import com.example.schoolmanagementsystem.Model.Student;
import com.example.schoolmanagementsystem.Repository.CourseRepository;
import com.example.schoolmanagementsystem.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public List<Student>getAllStudents(){
        return studentRepository.findAll();
    }

    public void addStudent(Student student){
        studentRepository.save(student);
    }

    public void updateStudent(Integer student_id, Student student){
        Student oldStudent = studentRepository.findStudentById(student_id);
        if(oldStudent==null){
            throw new ApiException("student not found");
        }

        oldStudent.setName(student.getName());
        oldStudent.setAge(student.getAge());
        oldStudent.setMajor(student.getMajor());
        oldStudent.setCourses(student.getCourses());

        studentRepository.save(oldStudent);
    }

    public void deleteStudent(Integer id){
        Student student = studentRepository.findStudentById(id);
        if(student==null) {
            throw new ApiException("student not found");
        }
        studentRepository.delete(student);
    }

    public void changeMajor(Integer student_id, String major){
        Student student = studentRepository.findStudentById(student_id);

        if(student==null) {
            throw new ApiException("student not found");
        }

        student.setMajor(major);
        // the change of major = drop all courses
        student.setCourses(null);
        studentRepository.save(student);
    }

    public Set<Student>getByCourse(Integer courseId){
        Course course = courseRepository.findCourseById(courseId);
        if(course == null){
            throw new ApiException("course not found");
        }

        return course.getStudents();
    }
}
