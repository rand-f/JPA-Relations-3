package com.example.schoolmanagementsystem.Controller;

import com.example.schoolmanagementsystem.Api.ApiResponse;
import com.example.schoolmanagementsystem.Model.Course;
import com.example.schoolmanagementsystem.Model.Student;
import com.example.schoolmanagementsystem.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/student")
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<?> getStudents(){
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<?>addStudent(@RequestBody @Valid Student student){
        studentService.addStudent(student);
        return ResponseEntity.ok(new ApiResponse("student added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?>updateStudent(@PathVariable Integer id,@RequestBody @Valid Student student){
        studentService.updateStudent(id, student);
        return ResponseEntity.ok(new ApiResponse("student updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?>deleteStudent(@PathVariable Integer id){
        studentService.deleteStudent(id);
        return ResponseEntity.ok(new ApiResponse("student deleted  successfully"));
    }

    @PutMapping("/change-major/{id}/{major}")
    public ResponseEntity<?>changeMajor(@PathVariable Integer id,@PathVariable String major){
        studentService.changeMajor(id, major);
        return ResponseEntity.ok(new ApiResponse("student major updated successfully"));
    }

    @GetMapping("/get-by-course/{courseid}")
    public ResponseEntity<?> getStudentsByCourse(@PathVariable Integer courseid){
        return ResponseEntity.ok(studentService.getByCourse(courseid));
    }

}
