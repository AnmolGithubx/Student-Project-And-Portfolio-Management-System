package com.studentworks.StudentWorks.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
// ready-made database helper, supports custom queries
import org.springframework.data.jpa.repository.Modifying;
//used on repository methods that modify the database, like INSERT, UPDATE, DELETE.
import org.springframework.data.jpa.repository.Query;
// defines the custom JPQL query.
import org.springframework.stereotype.Repository;
// marks a class as a DAO (Data Access Object) or repository layer.
import org.springframework.data.repository.query.Param;

import com.studentworks.StudentWorks.model.Faculty;

import jakarta.transaction.Transactional;

@Repository
public interface FacultyRepository extends JpaRepository<Faculty ,Integer>
{
    @Query("select f from Faculty f where f.email=?1 and f.password=?2")
    public Faculty checkfaclogin(String facemail, String facpwd);

    @Query("update Faculty f set f.status=?1 where f.id=?2")
    @Modifying
    @Transactional
    public int updateFacultyStatus(String status,int fid);

    public List<Faculty> findAll();

    @Query("SELECT f FROM Faculty f WHERE f.email = :email")
    Faculty findByEmail(@Param("email") String email);
}
