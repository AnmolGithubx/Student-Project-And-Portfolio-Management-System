package com.studentworks.StudentWorks.controller;

import com.studentworks.StudentWorks.model.Admin;
import com.studentworks.StudentWorks.model.Faculty;
import com.studentworks.StudentWorks.model.Student;
import com.studentworks.StudentWorks.service.AdminService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")   // all APIs start with /admin
public class AdminRestController
{
    @Autowired
    private AdminService adminService;

    // ---------- ADMIN LOGIN ----------
    @PostMapping("/login")
    public Admin checkAdminLogin(@RequestParam String uname, @RequestParam String pwd) {
        return adminService.checkadminlogin(uname, pwd);
    }

    // ---------- FACULTY MANAGEMENT ----------
    @PostMapping("/faculty/register")
    public String registerFaculty(@RequestBody Faculty faculty) {
        return adminService.FacultyRegistration(faculty);
    }

    @GetMapping("/faculties")
    public List<Faculty> getAllFaculties() {
        return adminService.ViewAllFaculties();
    }

    @PutMapping("/faculty/status/{id}")
    public String updateFacultyStatus(@PathVariable("id") int fid, @RequestParam String status) {
        return adminService.updatefacultystatus(status, fid);
    }

    @DeleteMapping("/faculty/{id}")
    public String deleteFaculty(@PathVariable("id") int fid) {
        return adminService.deletefac(fid);
    }

    @GetMapping("/faculties/count")
    public long getFacultyCount() {
        return adminService.faccount();
    }

    // ---------- STUDENT MANAGEMENT ----------
    @PostMapping("/student/register")
    public String registerStudent(@RequestBody Student student) {
        return adminService.StudentRegistration(student);
    }

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return adminService.ViewAllStudents();
    }

    @PutMapping("/student/status/{id}")
    public String updateStudentStatus(@PathVariable("id") int sid, @RequestParam String status) {
        return adminService.updatestudentstatus(status, sid);
    }

    @DeleteMapping("/student/{id}")
    public String deleteStudent(@PathVariable("id") int sid) {
        return adminService.deletestu(sid);
    }

    @GetMapping("/students/count")
    public long getStudentCount() {
        return adminService.stucount();
    }
}
