package com.student.controller;

import com.student.entity.Student;
import com.student.service.StudentService;
import com.student.util.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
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

        return ApiResponse.okList(students);
    }

    /**
     * 根据ID查询学生
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getStudentById(@PathVariable Long id) {
        return studentService.findById(id)
            .map(student -> ApiResponse.ok(student))
            .orElseGet(() -> ApiResponse.notFound("学生不存在"));
    }

    /**
     * 创建学生
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createStudent(
            @Validated @RequestBody Student student) {

        try {
            Student created = studentService.create(student);
            return ApiResponse.created(created, "创建成功");
        } catch (IllegalArgumentException e) {
            return ApiResponse.badRequest(e.getMessage());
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
            return ApiResponse.ok(updated, "更新成功");
        } catch (IllegalArgumentException e) {
            return ApiResponse.badRequest(e.getMessage());
        }
    }

    /**
     * 删除学生
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteStudent(@PathVariable Long id) {
        try {
            studentService.delete(id);
            return ApiResponse.okMessage("删除成功");
        } catch (IllegalArgumentException e) {
            return ApiResponse.badRequest(e.getMessage());
        }
    }
}
