package com.example.repository;

import com.example.dto.DepartmentAverageDto;
import com.example.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    @Query("SELECT new com.example.dto.DepartmentAverageDto(d.name, AVG(s.gpa)) " +
            "FROM Student s JOIN s.department d " +
            "GROUP BY d.id, d.name " +
            "HAVING AVG(s.gpa) > 3.0 " +
            "ORDER BY AVG(s.gpa) DESC")
    List<DepartmentAverageDto> findDepartmentAverageGpa();
}