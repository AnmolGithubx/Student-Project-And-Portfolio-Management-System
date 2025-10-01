package com.studentworks.StudentWorks.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.studentworks.StudentWorks.model.Student;
import com.studentworks.StudentWorks.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService
{
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Student checkstulogin(String stuemail, String stupwd)
    {
        Student student = studentRepository.findByEmail(stuemail);
        if(student != null && passwordEncoder.matches(stupwd, student.getPassword())) {
            return student;
        }
        return null;
    }

    @Override
    public String updateStudentProfile(Student student)
    {
        Student s = studentRepository.findById(student.getId()).get();

        s.setContact(student.getContact());
        s.setDateofbirth(student.getDateofbirth());
        s.setDepartment(student.getDepartment());
        s.setGender(student.getGender());
        s.setLocation(student.getLocation());
        s.setName(student.getName());
        s.setPassword(student.getPassword());

        studentRepository.save(s);

        return "Student Profile Updated Successfully";
    }

    @Override
    public Student displayStudentbyID(int sid)
    {
        return studentRepository.findById(sid).get();
    }

    @Override
    public String encryptPassword(String plainPassword) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'encryptPassword'");
    }

    @Override
    public boolean verifyPassword(String plainPassword, String hashedPassword) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'verifyPassword'");
    }

}
