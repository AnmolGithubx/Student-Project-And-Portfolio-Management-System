package com.studentworks.StudentWorks.service;

import com.studentworks.StudentWorks.model.Student;

public interface StudentService {
    public Student checkstulogin(String stuemail, String stupwd);
    public String updateStudentProfile(Student student);
    public Student displayStudentbyID(int sid);

    // New methods for password encryption and verification
    public String encryptPassword(String plainPassword);
    public boolean verifyPassword(String plainPassword, String hashedPassword);
}
