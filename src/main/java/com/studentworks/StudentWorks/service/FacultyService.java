package com.studentworks.StudentWorks.service;

import java.util.List;

import com.studentworks.StudentWorks.model.Faculty;
import com.studentworks.StudentWorks.model.Project;

public interface FacultyService
{
    public Faculty checkfaclogin(String facemail, String facpwd);
    public String updateFacultyProfile(Faculty faculty);
    public Faculty displayFacultybyID(int fid);
    public Faculty getFacultyById(int id);
    public List<Faculty> getAllFaculties();

}
