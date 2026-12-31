package com.tasks.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tasks.Entity.StudentEntity;

public interface StudentRepository
        extends JpaRepository<StudentEntity, Integer> {

    boolean existsByStudentEmail(String studentEmail);

}