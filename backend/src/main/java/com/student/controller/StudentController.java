package com.student.controller;

import com.student.common.ApiResponse;
import com.student.entity.Student;
import com.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {
    
    @Autowired
    private StudentService studentService;
    
    @GetMapping
    public ApiResponse<List<Student>> getAllStudents(
            @RequestParam(required = false) String name) {
        
        List<Student> students;
        if (name != null && !name.isEmpty()) {
            students = studentService.searchByName(name);
        } else {
            students = studentService.findAll();
        }
        
        return ApiResponse.successWithTotal(students, students.size());
    }
    
    @GetMapping("/{id}")
    public ApiResponse<Student> getStudentById(@PathVariable Long id) {
        return studentService.findById(id)
                .map(ApiResponse::success)
                .orElseGet(() -> {
                    throw new com.student.common.BusinessException("学生不存在", HttpStatus.NOT_FOUND);
                });
    }
    
    @PostMapping
    public ResponseEntity<ApiResponse<Student>> createStudent(
            @Validated @RequestBody Student student) {
        Student created = studentService.create(student);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(created, "创建成功"));
    }
    
    @PutMapping("/{id}")
    public ApiResponse<Student> updateStudent(
            @PathVariable Long id,
            @Validated @RequestBody Student student) {
        Student updated = studentService.update(id, student);
        return ApiResponse.success(updated, "更新成功");
    }
    
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteStudent(@PathVariable Long id) {
        studentService.delete(id);
        return ApiResponse.success("删除成功");
    }
}
