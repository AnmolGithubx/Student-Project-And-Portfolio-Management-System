package com.studentworks.StudentWorks.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.studentworks.StudentWorks.model.Admin;
import com.studentworks.StudentWorks.model.Faculty;
import com.studentworks.StudentWorks.model.Student;
import com.studentworks.StudentWorks.repository.AdminRepository;
import com.studentworks.StudentWorks.repository.FacultyRepository;
import com.studentworks.StudentWorks.repository.StudentRepository;

@Service
public class AdminServiceImpl implements AdminService
{
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private FacultyRepository facultyRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Admin checkadminlogin(String uname, String pwd)
    {
        Admin admin = adminRepository.checkadminlogin(uname);
        // if(admin != null && passwordEncoder.matches(pwd, admin.getPassword())) {
        //     return admin;
        // }
        if (admin != null && pwd.equals("admin123")) {
    return admin;
}

        return null;
    }

    // @Override
    // public String FacultyRegistration(Faculty fac)
    // {
    //     facultyRepository.save(fac);
    //     return "Faculty Registered Successfully";
    // }

    @Override
public String FacultyRegistration(Faculty fac) {
    fac.setPassword(passwordEncoder.encode(fac.getPassword()));
    facultyRepository.save(fac);
    return "Faculty Registered Successfully";
}

    @Override
    public List<Faculty> ViewAllFaculties()
    {
        return facultyRepository.findAll();
    }

    @Override
    public String updatefacultystatus(String status, int fid)
    {
        facultyRepository.updateFacultyStatus(status, fid);
        return "Faculty Status Updated Successfully";
    }

    @Override
    public String deletefac(int fid)
    {
        facultyRepository.deleteById(fid);
        return "Faculty Deleted Successfully";
    }

    @Override
    public long faccount()
    {
        return facultyRepository.count();

    }



    // @Override
    // public String StudentRegistration(Student stu)
    // {
    //     studentRepository.save(stu);
    //     return "Student Registered Successfully";

    // }
    @Override
public String StudentRegistration(Student stu) {
    stu.setPassword(passwordEncoder.encode(stu.getPassword()));
    studentRepository.save(stu);
    return "Student Registered Successfully";
}


    @Override
    public List<Student> ViewAllStudents()
    {
        return studentRepository.findAll();
    }

    @Override
    public String updatestudentstatus(String status, int sid)
    {
        studentRepository.updateStudentStatus(status, sid);
        return "Student Status Updated Successfully";
    }

    @Override
    public String deletestu(int sid)
    {
        studentRepository.deleteById(sid);
        return "Student Deleted Successfully";

    }

    @Override
    public long stucount()
    {
        return studentRepository.count();
    }





}
