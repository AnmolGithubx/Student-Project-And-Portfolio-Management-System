package com.studentworks.StudentWorks.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.studentworks.StudentWorks.model.Faculty;
import com.studentworks.StudentWorks.repository.FacultyRepository;

@Service
public class FacultyServiceImpl implements FacultyService
{
    @Autowired
    public FacultyRepository facultyRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    public Faculty checkfaclogin(String facemail, String facpwd)
    {
        Faculty faculty = facultyRepository.findByEmail(facemail);
        if(faculty != null && passwordEncoder.matches(facpwd, faculty.getPassword())) {
            return faculty;
        }
        return null;
    }


    @Override
    public String updateFacultyProfile(Faculty faculty)
    {
        Faculty f = facultyRepository.findById(faculty.getId()).get();

        f.setContact(faculty.getContact());
        f.setDateofbirth(faculty.getDateofbirth());
        f.setDepartment(faculty.getDepartment());
        f.setGender(faculty.getGender());
        f.setLocation(faculty.getLocation());
        f.setName(faculty.getName());
        f.setPassword(faculty.getPassword());

        facultyRepository.save(f);

        return "Faculty Updated Successfully";
    }


    @Override
    public Faculty displayFacultybyID(int fid)
    {
        return facultyRepository.findById(fid).get();

    }


    @Override
    public Faculty getFacultyById(int id)
    {
        return facultyRepository.findById(id).orElse(null);
    }


    @Override
    public List<Faculty> getAllFaculties()
    {
        return facultyRepository.findAll();
    }

}
