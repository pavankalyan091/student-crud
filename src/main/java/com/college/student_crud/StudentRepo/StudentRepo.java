package com.college.student_crud.StudentRepo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.college.student_crud.entity.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Long> {
}
