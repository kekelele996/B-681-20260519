package com.student.controller;

import com.student.common.Result;
import com.student.entity.Student;
import com.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 学生管理控制器
 */
@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {
    
    @Autowired
    private StudentService studentService;
    
    /**
     * 查询所有学生
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllStudents(
            @RequestParam(required = false) String name) {
        
        List<Student> students;
        if (name != null && !name.isEmpty()) {
            students = studentService.searchByName(name);
        } else {
            students = studentService.findAll();
        }
        
        return ResponseEntity.ok(Result.success(students)
            .put("total", students.size())
            .toMap());
    }
    
    /**
     * 根据ID查询学生
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getStudentById(@PathVariable Long id) {
        return studentService.findById(id)
            .map(student -> ResponseEntity.ok(Result.success(student).toMap()))
            .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Result.error("学生不存在").toMap()));
    }
    
    /**
     * 创建学生
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createStudent(
            @Validated @RequestBody Student student) {
        
        try {
            Student created = studentService.create(student);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(Result.success(created, "创建成功").toMap());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Result.error(e.getMessage()).toMap());
        }
    }
    
    /**
     * 更新学生信息
     */
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateStudent(
            @PathVariable Long id,
            @Validated @RequestBody Student student) {
        
        try {
            Student updated = studentService.update(id, student);
            return ResponseEntity.ok(Result.success(updated, "更新成功").toMap());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Result.error(e.getMessage()).toMap());
        }
    }
    
    /**
     * 删除学生
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteStudent(@PathVariable Long id) {
        try {
            studentService.delete(id);
            return ResponseEntity.ok(Result.success("删除成功").toMap());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Result.error(e.getMessage()).toMap());
        }
    }
}
