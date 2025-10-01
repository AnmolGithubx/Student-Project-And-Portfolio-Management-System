package com.studentworks.StudentWorks.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.studentworks.StudentWorks.model.Admin;

import jakarta.transaction.Transactional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, String>
{
    @Query("select a from Admin a where a.username=?1")
    public Admin checkadminlogin(String uname);

    @Query("delete from Faculty f where email=?1")
    @Modifying
    @Transactional
    public int deletefacByEmail(String email);

    @Query("delete from Student s where email=?1")
    @Modifying
    @Transactional
    public int deletestuByEmail(String email);

}